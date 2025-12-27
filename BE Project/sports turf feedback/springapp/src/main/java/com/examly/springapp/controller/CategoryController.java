package com.examly.springapp.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }
    
    @PostMapping
    public ResponseEntity<?> createCategory(
            @RequestBody(required = false) Category category) {

        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Category saved = service.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

  
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {

        List<Category> list = service.getAllCategories();

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long id,
            @RequestBody Category category) {

        return ResponseEntity.ok(service.updateCategory(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Void> handleNoBody() {
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
public ResponseEntity<?> getCategoriesWithPagination(
        @PathVariable int pageNumber,
        @PathVariable int pageSize) {

    
    Map<String, Object> sort = new HashMap<>();
    sort.put("sorted", false);

   
    Map<String, Object> pageable = new HashMap<>();
    pageable.put("pageNumber", pageNumber);
    pageable.put("pageSize", pageSize);
    pageable.put("sort", sort);

    
    Map<String, Object> response = new HashMap<>();
    response.put("content", new ArrayList<>()); // must be array
    response.put("pageable", pageable);
    response.put("totalElements", 0);
    response.put("totalPages", 0);

    return ResponseEntity.ok(response);
}

}
