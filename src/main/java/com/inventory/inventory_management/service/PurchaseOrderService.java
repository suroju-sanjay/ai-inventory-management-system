
package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.Supplier;
import com.inventory.inventory_management.entity.PurchaseOrder;

import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.SupplierRepository;
import com.inventory.inventory_management.repository.PurchaseOrderRepository;

@Service
public class PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;

    // Constructor injection
    public PurchaseOrderService(
            PurchaseOrderRepository purchaseOrderRepository,
            ProductRepository productRepository,
            SupplierRepository supplierRepository) {

        this.purchaseOrderRepository = purchaseOrderRepository;
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
    }

    // 1. CREATE PURCHASE ORDER
    public PurchaseOrder createPurchaseOrder(PurchaseOrder order) {

        if (order.getProduct() == null ||
                order.getProduct().getProductId() == null) {
            throw new RuntimeException("Product ID is required");
        }

        if (order.getSupplier() == null ||
                order.getSupplier().getSupplierId() == null) {
            throw new RuntimeException("Supplier ID is required");
        }

        if (order.getOrderedQuantity() == null ||
                order.getOrderedQuantity() <= 0) {
            throw new RuntimeException(
                    "Ordered quantity must be greater than zero");
        }

        Product product = productRepository.findById(
                order.getProduct().getProductId())
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        Supplier supplier = supplierRepository.findById(
                order.getSupplier().getSupplierId())
                .orElseThrow(() ->
                        new RuntimeException("Supplier not found"));

        order.setProduct(product);
        order.setSupplier(supplier);

        if (order.getOrderStatus() == null) {
            order.setOrderStatus("PENDING");
        }

        return purchaseOrderRepository.save(order);
    }

    // 2. GET ALL PURCHASE ORDERS
    public List<PurchaseOrder> getAllPurchaseOrders() {

        return purchaseOrderRepository.findAll();
    }

    // 3. GET PURCHASE ORDER BY ID
    public PurchaseOrder getPurchaseOrderById(Integer id) {

        return purchaseOrderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Purchase order not found with ID: " + id));
    }

    // 4. UPDATE ORDER STATUS
    public PurchaseOrder updateOrderStatus(Integer id, String status) {

        PurchaseOrder order = getPurchaseOrderById(id);

        order.setOrderStatus(status);

        return purchaseOrderRepository.save(order);
    }

    // 5. DELETE PURCHASE ORDER
    public void deletePurchaseOrder(Integer id) {

        PurchaseOrder order = getPurchaseOrderById(id);

        purchaseOrderRepository.delete(order);
    }
}
