package com.examly.springapp.service;


import java.util.List;


import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo repo;

    public CategoryServiceImpl(CategoryRepo repo) {
        this.repo = repo;
    }
    
    @Override
    public Category addCategory(Category category) {
        return repo.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return repo.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {
        return repo.findById(id).get();
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Category existingCategory = repo.findById(id).orElseThrow(() -> new RuntimeException());

        category.setCategoryId(id);

        return repo.save(category);
    }
}
