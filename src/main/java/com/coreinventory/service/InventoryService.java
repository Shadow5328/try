package com.coreinventory.service;

import com.coreinventory.dto.DashboardSummaryDto;
import com.coreinventory.dto.InventoryDtos.*;
import com.coreinventory.model.entity.*;

import java.util.List;

public interface InventoryService {
    Receipt createReceipt(ReceiptRequest request);
    List<Receipt> listReceipts();
    Receipt validateReceipt(Long id);
    DeliveryOrder createDelivery(DeliveryRequest request);
    List<DeliveryOrder> listDeliveries();
    DeliveryOrder validateDelivery(Long id);
    Transfer createTransfer(TransferRequest request);
    List<Transfer> listTransfers();
    StockAdjustment createAdjustment(AdjustmentRequest request);
    List<StockAdjustment> listAdjustments();
    List<StockLedger> listLedger();
    DashboardSummaryDto dashboardSummary();
}
