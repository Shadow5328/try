package com.coreinventory.controller;

import com.coreinventory.dto.DashboardSummaryDto;
import com.coreinventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final InventoryService service;
    @GetMapping("/summary")
    public DashboardSummaryDto summary() { return service.dashboardSummary(); }
}
