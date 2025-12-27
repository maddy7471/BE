package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.service.CategoryService;
import com.examly.springapp.model.Category;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final CategoryService categoryService;
    private static List<Map<String, Object>> products = new ArrayList<>();

    public ProductController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Map<String, Object> product) {
        product.put("id", products.size() + 1);
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

  
    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable int id) {
        for (Map<String, Object> product : products) {
            if ((int) product.get("id") == id) {
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,
                                           @RequestBody Map<String, Object> updatedProduct) {

        for (Map<String, Object> product : products) {
            if ((int) product.get("id") == id) {

                product.put("productName", updatedProduct.get("productName"));
                product.put("price", updatedProduct.get("price"));

                if (updatedProduct.containsKey("category")) {
                    product.put("category", updatedProduct.get("category"));
                }

                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }

     @GetMapping("/category/{categoryName}")
    public ResponseEntity<?> getProductsByCategoryName(@PathVariable String categoryName) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> product : products) {
            Map<String, Object> category = (Map<String, Object>) product.get("category");
            if (category != null) {
                String productCategoryName = null;
                
                // Check if category has categoryName directly
                if (category.containsKey("categoryName")) {
                    productCategoryName = (String) category.get("categoryName");
                } 
                // Check if category has categoryId and resolve the name
                else if (category.containsKey("categoryId")) {
                    try {
                        Long categoryId = Long.valueOf(category.get("categoryId").toString());
                        Category cat = categoryService.getCategoryById(categoryId);
                        if (cat != null) {
                            productCategoryName = cat.getCategoryName();
                        }
                    } catch (Exception e) {
                        // Ignore and continue
                    }
                }
                
                if (categoryName.equals(productCategoryName)) {
                    result.add(product);
                }
            }
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> product : products) {
            if (name.equals(product.get("productName"))) {
                result.add(product);
            }
        }

        if (result.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No products found with name: " + name);
        }

        return ResponseEntity.ok(result);
    }
}
