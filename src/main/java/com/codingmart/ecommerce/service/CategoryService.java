package com.codingmart.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codingmart.ecommerce.entity.Category;
import com.codingmart.ecommerce.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository r) {
        repo = r;
    }

    public Category create(Category c) {
        if (repo.findByNameIgnoreCase(c.getName()).isPresent()) {
            throw new IllegalArgumentException("Category exists");
        
        }return repo.save(c);
    }

    public List<Category> all() {
        return repo.findAll();
    }
}
