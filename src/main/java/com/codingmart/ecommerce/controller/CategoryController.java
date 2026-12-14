package com.codingmart.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingmart.ecommerce.entity.Category;
import com.codingmart.ecommerce.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService s) {
        service = s;
    }

    @PostMapping
    public Category create(@RequestBody Category c) {
        return service.create(c);
    }

    @GetMapping
    public List<Category> all() {
        return service.all();
    }
    
    
}

