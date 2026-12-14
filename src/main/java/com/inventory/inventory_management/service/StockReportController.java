package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.inventory.inventory_management.dto.StockReportResponse;
import com.inventory.inventory_management.entity.StockTransaction;

@RestController
@RequestMapping("/api/reports")
public class StockReportController {

    private final StockReportService stockReportService;

    public StockReportController(StockReportService stockReportService) {
        this.stockReportService = stockReportService;
    }

    @GetMapping("/stock-summary")
    public StockReportResponse getStockSummary() {
        return stockReportService.getStockSummary();
    }

    @GetMapping("/stock-out")
    public List<StockTransaction> getStockOutTransactions() {
        return stockReportService.getStockOutTransactions();
    }
}