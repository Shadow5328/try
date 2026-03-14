package com.coreinventory.service.impl;

import com.coreinventory.dto.DashboardSummaryDto;
import com.coreinventory.dto.InventoryDtos.*;
import com.coreinventory.exception.ResourceNotFoundException;
import com.coreinventory.model.entity.*;
import com.coreinventory.repository.*;
import com.coreinventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final ReceiptRepository receiptRepository;
    private final DeliveryOrderRepository deliveryOrderRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final StockRepository stockRepository;
    private final TransferRepository transferRepository;
    private final StockAdjustmentRepository stockAdjustmentRepository;
    private final StockLedgerRepository stockLedgerRepository;

    private Product product(Long id){ return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found")); }
    private Warehouse warehouse(Long id){ return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found")); }

    private Stock upsertStock(Product p, Warehouse w, int delta) {
        Stock stock = stockRepository.findByProductAndWarehouse(p, w).orElse(Stock.builder().product(p).warehouse(w).quantity(0).build());
        int newQty = stock.getQuantity() + delta;
        if (newQty < 0) throw new IllegalArgumentException("Insufficient stock");
        stock.setQuantity(newQty);
        return stockRepository.save(stock);
    }

    private void ledger(Product p, Warehouse w, String action, int quantity, Long ref) {
        stockLedgerRepository.save(StockLedger.builder().product(p).warehouse(w).actionType(action).quantity(quantity).referenceId(ref).build());
    }

    @Override @Transactional
    public Receipt createReceipt(ReceiptRequest request) {
        Receipt receipt = Receipt.builder().supplier(request.getSupplier()).status("PENDING").build();
        receipt = receiptRepository.save(receipt);
        for (var i : request.getItems()) {
            receipt.getItems().add(ReceiptItem.builder().receipt(receipt).product(product(i.getProductId())).warehouse(warehouse(i.getWarehouseId())).quantity(i.getQuantity()).build());
        }
        return receiptRepository.save(receipt);
    }

    @Override public List<Receipt> listReceipts() { return receiptRepository.findAll(); }

    @Override @Transactional
    public Receipt validateReceipt(Long id) {
        Receipt r = receiptRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Receipt not found"));
        if ("VALIDATED".equals(r.getStatus())) return r;
        r.setStatus("VALIDATED");
        for (ReceiptItem item : r.getItems()) {
            upsertStock(item.getProduct(), item.getWarehouse(), item.getQuantity());
            ledger(item.getProduct(), item.getWarehouse(), "RECEIPT", item.getQuantity(), r.getId());
        }
        return receiptRepository.save(r);
    }

    @Override @Transactional
    public DeliveryOrder createDelivery(DeliveryRequest request) {
        DeliveryOrder d = DeliveryOrder.builder().customer(request.getCustomer()).status("PENDING").build();
        d = deliveryOrderRepository.save(d);
        for (var i : request.getItems()) {
            d.getItems().add(DeliveryItem.builder().deliveryOrder(d).product(product(i.getProductId())).warehouse(warehouse(i.getWarehouseId())).quantity(i.getQuantity()).build());
        }
        return deliveryOrderRepository.save(d);
    }

    @Override public List<DeliveryOrder> listDeliveries() { return deliveryOrderRepository.findAll(); }

    @Override @Transactional
    public DeliveryOrder validateDelivery(Long id) {
        DeliveryOrder d = deliveryOrderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Delivery not found"));
        if ("VALIDATED".equals(d.getStatus())) return d;
        d.setStatus("VALIDATED");
        for (DeliveryItem item : d.getItems()) {
            upsertStock(item.getProduct(), item.getWarehouse(), -item.getQuantity());
            ledger(item.getProduct(), item.getWarehouse(), "DELIVERY", -item.getQuantity(), d.getId());
        }
        return deliveryOrderRepository.save(d);
    }

    @Override @Transactional
    public Transfer createTransfer(TransferRequest request) {
        Product p = product(request.getProductId());
        Warehouse from = warehouse(request.getFromWarehouseId());
        Warehouse to = warehouse(request.getToWarehouseId());
        upsertStock(p, from, -request.getQuantity());
        upsertStock(p, to, request.getQuantity());
        Transfer t = transferRepository.save(Transfer.builder().product(p).fromWarehouse(from).toWarehouse(to).quantity(request.getQuantity()).build());
        ledger(p, from, "TRANSFER_OUT", -request.getQuantity(), t.getId());
        ledger(p, to, "TRANSFER_IN", request.getQuantity(), t.getId());
        return t;
    }

    @Override public List<Transfer> listTransfers() { return transferRepository.findAll(); }

    @Override @Transactional
    public StockAdjustment createAdjustment(AdjustmentRequest request) {
        Product p = product(request.getProductId());
        Warehouse w = warehouse(request.getWarehouseId());
        Stock s = stockRepository.findByProductAndWarehouse(p, w).orElse(Stock.builder().product(p).warehouse(w).quantity(0).build());
        int difference = request.getCountedQuantity() - s.getQuantity();
        s.setQuantity(request.getCountedQuantity());
        stockRepository.save(s);
        StockAdjustment a = stockAdjustmentRepository.save(StockAdjustment.builder().product(p).warehouse(w).countedQuantity(request.getCountedQuantity()).difference(difference).build());
        ledger(p, w, "ADJUSTMENT", difference, a.getId());
        return a;
    }

    @Override public List<StockAdjustment> listAdjustments() { return stockAdjustmentRepository.findAll(); }
    @Override public List<StockLedger> listLedger() { return stockLedgerRepository.findAll(); }

    @Override
    public DashboardSummaryDto dashboardSummary() {
        long lowStock = stockRepository.findAll().stream().filter(s -> s.getProduct().getReorderLevel() != null && s.getQuantity() < s.getProduct().getReorderLevel()).count();
        return new DashboardSummaryDto(productRepository.count(), lowStock, receiptRepository.countByStatus("PENDING"),
                deliveryOrderRepository.countByStatus("PENDING"), transferRepository.count());
    }
}
