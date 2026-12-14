package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.inventory_management.dto.StockReportResponse;
import com.inventory.inventory_management.entity.StockTransaction;
import com.inventory.inventory_management.repository.StockTransactionRepository;

@Service
public class StockReportService {

    private final StockTransactionRepository stockTransactionRepository;

    public StockReportService(
            StockTransactionRepository stockTransactionRepository) {

        this.stockTransactionRepository = stockTransactionRepository;
    }

    public StockReportResponse getStockSummary() {

        Long totalStockIn =
                stockTransactionRepository.getTotalQuantityByType("IN");

        Long totalStockOut =
                stockTransactionRepository.getTotalQuantityByType("OUT");

        Long totalTransactions =
                stockTransactionRepository.count();

        return new StockReportResponse(
                totalStockIn,
                totalStockOut,
                totalTransactions);
    }

    public List<StockTransaction> getStockOutTransactions() {

        return stockTransactionRepository
                .findByTransactionTypeOrderByTransactionDateDesc("OUT");
    }
}