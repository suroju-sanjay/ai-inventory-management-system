package com.inventory.inventory_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.inventory.inventory_management.entity.StockTransaction;

public interface StockTransactionRepository
        extends JpaRepository<StockTransaction, Integer> {

    @Query("SELECT COALESCE(SUM(t.quantity), 0) FROM StockTransaction t "
         + "WHERE t.transactionType = :type")
    Long getTotalQuantityByType(@Param("type") String type);

    List<StockTransaction> findByTransactionTypeOrderByTransactionDateDesc(
            String transactionType);
}