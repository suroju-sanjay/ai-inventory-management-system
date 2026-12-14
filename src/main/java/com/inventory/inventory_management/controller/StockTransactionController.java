package com.inventory.inventory_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.inventory.inventory_management.entity.StockTransaction;
import com.inventory.inventory_management.service.StockTransactionService;

@RestController
@RequestMapping("/api/stock")
public class StockTransactionController {

    private final StockTransactionService stockTransactionService;

    public StockTransactionController(
            StockTransactionService stockTransactionService) {
        this.stockTransactionService = stockTransactionService;
    }

    @PostMapping("/in")
    public StockTransaction stockIn(
            @RequestParam Integer productId,
            @RequestParam Integer quantity,
            @RequestParam(required = false) String notes) {

        return stockTransactionService.stockIn(
                productId, quantity, notes);
    }

    @PostMapping("/out")
    public StockTransaction stockOut(
            @RequestParam Integer productId,
            @RequestParam Integer quantity,
            @RequestParam(required = false) String notes) {

        return stockTransactionService.stockOut(
                productId, quantity, notes);
    }

    @GetMapping
    public List<StockTransaction> getAllTransactions() {
        return stockTransactionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public StockTransaction getTransactionById(
            @PathVariable Integer id) {

        return stockTransactionService.getTransactionById(id);
    }
}