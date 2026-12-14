
package com.inventory.inventory_management.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private long totalProducts;
    private long totalStock;
    private BigDecimal totalInventoryValue;
    private long lowStockProducts;
    private long outOfStockProducts;

    public DashboardResponse(long totalProducts, long totalStock,
            BigDecimal totalInventoryValue, long lowStockProducts,
            long outOfStockProducts) {

        this.totalProducts = totalProducts;
        this.totalStock = totalStock;
        this.totalInventoryValue = totalInventoryValue;
        this.lowStockProducts = lowStockProducts;
        this.outOfStockProducts = outOfStockProducts;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public long getTotalStock() {
        return totalStock;
    }

    public BigDecimal getTotalInventoryValue() {
        return totalInventoryValue;
    }

    public long getLowStockProducts() {
        return lowStockProducts;
    }

    public long getOutOfStockProducts() {
        return outOfStockProducts;
    }
}
