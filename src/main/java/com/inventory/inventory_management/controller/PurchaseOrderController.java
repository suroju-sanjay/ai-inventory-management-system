
package com.inventory.inventory_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.inventory.inventory_management.entity.PurchaseOrder;
import com.inventory.inventory_management.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    // Constructor injection
    public PurchaseOrderController(
            PurchaseOrderService purchaseOrderService) {

        this.purchaseOrderService = purchaseOrderService;
    }

    // 1. CREATE PURCHASE ORDER
    @PostMapping
    public PurchaseOrder createPurchaseOrder(
            @RequestBody PurchaseOrder order) {

        return purchaseOrderService.createPurchaseOrder(order);
    }

    // 2. GET ALL PURCHASE ORDERS
    @GetMapping
    public List<PurchaseOrder> getAllPurchaseOrders() {

        return purchaseOrderService.getAllPurchaseOrders();
    }

    // 3. GET PURCHASE ORDER BY ID
    @GetMapping("/{id}")
    public PurchaseOrder getPurchaseOrderById(
            @PathVariable Integer id) {

        return purchaseOrderService.getPurchaseOrderById(id);
    }

    // 4. UPDATE ORDER STATUS
    @PutMapping("/{id}/status")
    public PurchaseOrder updateOrderStatus(
            @PathVariable Integer id,
            @RequestParam String status) {

        return purchaseOrderService.updateOrderStatus(id, status);
    }

    // 5. DELETE PURCHASE ORDER
    @DeleteMapping("/{id}")
    public String deletePurchaseOrder(
            @PathVariable Integer id) {

        purchaseOrderService.deletePurchaseOrder(id);

        return "Purchase order deleted successfully";
    }
}
