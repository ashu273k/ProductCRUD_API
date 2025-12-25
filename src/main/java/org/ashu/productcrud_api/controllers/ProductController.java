package org.ashu.productcrud_api.controllers;

import org.ashu.productcrud_api.models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private Map<Long, Product> productStore = new HashMap<>();
    private AtomicLong idCounter = new AtomicLong(1);

    // Constructor -> Sample Data
    public ProductController() {
        productStore.put(1L, new Product(1L, "Laptop", 55000, "Electronics"));
        productStore.put(2L, new Product(2L, "Table", 8000, "Furniture"));
        idCounter.set(3);
    }

    // ✅ GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAllProducts() {
        return new ArrayList<>(productStore.values());
    }

    // ✅ GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable long id) {
        Product product = productStore.get(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    // 📝 CREATE PRODUCT
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product input) {
        Long id = idCounter.getAndIncrement();
        Product newProduct = new Product(
                id,
                input.getName(),
                input.getPrice(),
                input.getCategory()
        );
        productStore.put(id, newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    // 🗒️ UPDATE PRODUCT
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @RequestBody Product input
    ) {
        Product existing = productStore.get(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        existing.setName(input.getName());
        existing.setPrice(input.getPrice());
        existing.setCategory(input.getCategory());

        return ResponseEntity.ok(existing);
    }

    // 🗑️ DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id) {
        if (!productStore.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        productStore.remove(id);
        return ResponseEntity.noContent().build();
    }

    // ⭐ BONUS: COUNT PRODUCTS
    @GetMapping("/count")
    public int countProducts() {
        return productStore.size();
    }

}
