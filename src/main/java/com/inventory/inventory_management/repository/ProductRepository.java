
package com.inventory.inventory_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inventory.inventory_management.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Find products whose quantity is at or below minimum stock.
    // Exclude products with zero stock because they are out of stock.
    @Query("SELECT p FROM Product p WHERE p.quantity > 0 AND p.quantity <= p.minimumStock")
    List<Product> findLowStockProducts();

}
