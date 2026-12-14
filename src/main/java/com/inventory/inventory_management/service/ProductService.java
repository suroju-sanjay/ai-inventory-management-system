
package com.inventory.inventory_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.Supplier;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.SupplierRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository,
                          SupplierRepository supplierRepository) {

        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
    }

    // 1. ADD PRODUCT
    public Product addProduct(Product product) {

        if (product.getSupplier() != null) {

            Integer supplierId =
                    product.getSupplier().getSupplierId();

            Supplier supplier = supplierRepository.findById(supplierId)
                    .orElseThrow(() ->
                        new RuntimeException("Supplier not found"));

            product.setSupplier(supplier);
        }

        return productRepository.save(product);
    }

    // 2. GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    // 3. GET PRODUCT BY ID
    public Product getProductById(Integer id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found with ID: " + id));
    }

    // 4. UPDATE PRODUCT
    public Product updateProduct(Integer id, Product updatedProduct) {

        Product existingProduct = getProductById(id);

        existingProduct.setProductName(
                updatedProduct.getProductName());

        existingProduct.setSku(
                updatedProduct.getSku());

        existingProduct.setDescription(
                updatedProduct.getDescription());

        existingProduct.setPrice(
                updatedProduct.getPrice());

        existingProduct.setQuantity(
                updatedProduct.getQuantity());

        existingProduct.setMinimumStock(
                updatedProduct.getMinimumStock());

        if (updatedProduct.getSupplier() != null) {

            Integer supplierId =
                    updatedProduct.getSupplier().getSupplierId();

            Supplier supplier = supplierRepository.findById(supplierId)
                    .orElseThrow(() ->
                        new RuntimeException("Supplier not found"));

            existingProduct.setSupplier(supplier);
        }

        return productRepository.save(existingProduct);
    }

    // 5. DELETE PRODUCT
    public void deleteProduct(Integer id) {

        Product product = getProductById(id);

        productRepository.delete(product);
    }

    // 6. GET LOW-STOCK PRODUCTS
    public List<Product> getLowStockProducts() {

        return productRepository.findLowStockProducts();
    }
}
