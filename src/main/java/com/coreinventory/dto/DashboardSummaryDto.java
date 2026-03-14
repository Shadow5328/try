package com.coreinventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardSummaryDto {
    private long totalProducts;
    private long lowStockItems;
    private long pendingReceipts;
    private long pendingDeliveries;
    private long scheduledTransfers;
}
