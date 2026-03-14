package com.coreinventory.controller;

import com.coreinventory.dto.InventoryDtos.*;
import com.coreinventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService service;

    @PostMapping("/receipts") public Object createReceipt(@RequestBody ReceiptRequest request){ return service.createReceipt(request); }
    @GetMapping("/receipts") public Object listReceipts(){ return service.listReceipts(); }
    @PostMapping("/receipts/{id}/validate") public Object validateReceipt(@PathVariable Long id){ return service.validateReceipt(id); }

    @PostMapping("/deliveries") public Object createDelivery(@RequestBody DeliveryRequest request){ return service.createDelivery(request); }
    @GetMapping("/deliveries") public Object listDeliveries(){ return service.listDeliveries(); }
    @PostMapping("/deliveries/{id}/validate") public Object validateDelivery(@PathVariable Long id){ return service.validateDelivery(id); }

    @PostMapping("/transfers") public Object createTransfer(@RequestBody TransferRequest request){ return service.createTransfer(request); }
    @GetMapping("/transfers") public Object listTransfers(){ return service.listTransfers(); }

    @PostMapping("/adjustments") public Object createAdjustment(@RequestBody AdjustmentRequest request){ return service.createAdjustment(request); }
    @GetMapping("/adjustments") public Object listAdjustments(){ return service.listAdjustments(); }

    @GetMapping("/ledger") public Object ledger(){ return service.listLedger(); }
}
