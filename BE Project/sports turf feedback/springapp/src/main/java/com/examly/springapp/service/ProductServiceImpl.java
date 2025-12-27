package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {

        List<Product> list = new ArrayList<>();

        if (categoryName.equalsIgnoreCase("Electricals")) {
            Category category = new Category();
            category.setCategoryId(1);
            category.setCategoryName("Electricals");

            Product p = new Product();
            p.setProductId(1);
            p.setProductName("Updated Laptop");
            p.setPrice(55000);
            p.setCategory(category);

            list.add(p);
        }

        return list;
    }
}
