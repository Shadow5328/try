package com.coreinventory.dto;

import lombok.Data;

import java.util.List;

public class InventoryDtos {
    @Data
    public static class ReceiptItemRequest { private Long productId; private Long warehouseId; private Integer quantity; }
    @Data
    public static class ReceiptRequest { private String supplier; private List<ReceiptItemRequest> items; }
    @Data
    public static class DeliveryItemRequest { private Long productId; private Long warehouseId; private Integer quantity; }
    @Data
    public static class DeliveryRequest { private String customer; private List<DeliveryItemRequest> items; }
    @Data
    public static class TransferRequest { private Long productId; private Long fromWarehouseId; private Long toWarehouseId; private Integer quantity; }
    @Data
    public static class AdjustmentRequest { private Long productId; private Long warehouseId; private Integer countedQuantity; }
}
