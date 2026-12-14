package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.StockTransaction;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.StockTransactionRepository;

@Service
public class StockTransactionService {

    private final StockTransactionRepository stockTransactionRepository;
    private final ProductRepository productRepository;

    public StockTransactionService(
            StockTransactionRepository stockTransactionRepository,
            ProductRepository productRepository) {

        this.stockTransactionRepository = stockTransactionRepository;
        this.productRepository = productRepository;
    }

    // STOCK IN
    @Transactional
    public StockTransaction stockIn(
            Integer productId, Integer quantity, String notes) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);

        StockTransaction transaction = new StockTransaction();

        transaction.setProduct(product);
        transaction.setTransactionType("IN");
        transaction.setQuantity(quantity);
        transaction.setNotes(notes);

        return stockTransactionRepository.save(transaction);
    }

    // STOCK OUT
    @Transactional
    public StockTransaction stockOut(
            Integer productId, Integer quantity, String notes) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Insufficient stock available");
        }

        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);

        StockTransaction transaction = new StockTransaction();

        transaction.setProduct(product);
        transaction.setTransactionType("OUT");
        transaction.setQuantity(quantity);
        transaction.setNotes(notes);

        return stockTransactionRepository.save(transaction);
    }

    // GET ALL TRANSACTIONS
    public List<StockTransaction> getAllTransactions() {
        return stockTransactionRepository.findAll();
    }

    // GET TRANSACTION BY ID
    public StockTransaction getTransactionById(Integer id) {
        return stockTransactionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transaction not found"));
    }
}