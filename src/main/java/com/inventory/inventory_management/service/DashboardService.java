
package com.inventory.inventory_management.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.inventory_management.dto.DashboardResponse;
import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.repository.ProductRepository;

@Service
public class DashboardService {

    private final ProductRepository productRepository;

    public DashboardService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public DashboardResponse getDashboardData() {

        List<Product> products = productRepository.findAll();

        long totalProducts = products.size();

        long totalStock = 0;
        long lowStockProducts = 0;
        long outOfStockProducts = 0;

        BigDecimal totalInventoryValue = BigDecimal.ZERO;

        for (Product product : products) {

            int quantity = product.getQuantity();
            int minimumStock = product.getMinimumStock();

            totalStock += quantity;

            BigDecimal productValue =
                    product.getPrice().multiply(
                            BigDecimal.valueOf(quantity));

            totalInventoryValue =
                    totalInventoryValue.add(productValue);

            if (quantity == 0) {
                outOfStockProducts++;
            } else if (quantity <= minimumStock) {
                lowStockProducts++;
            }
        }

        return new DashboardResponse(
                totalProducts,
                totalStock,
                totalInventoryValue,
                lowStockProducts,
                outOfStockProducts
        );
    }
}
