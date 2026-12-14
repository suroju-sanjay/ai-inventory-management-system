package com.inventory.inventory_management.dto;

public class StockReportResponse {

    private Long totalStockIn;
    private Long totalStockOut;
    private Long totalTransactions;

    public StockReportResponse(
            Long totalStockIn,
            Long totalStockOut,
            Long totalTransactions) {

        this.totalStockIn = totalStockIn;
        this.totalStockOut = totalStockOut;
        this.totalTransactions = totalTransactions;
    }

    public Long getTotalStockIn() {
        return totalStockIn;
    }

    public Long getTotalStockOut() {
        return totalStockOut;
    }

    public Long getTotalTransactions() {
        return totalTransactions;
    }
}