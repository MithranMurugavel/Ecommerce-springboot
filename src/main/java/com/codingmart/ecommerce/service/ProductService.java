package com.codingmart.ecommerce.service;

import java.util.NoSuchElementException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.codingmart.ecommerce.dto.ProductRequest;
import com.codingmart.ecommerce.entity.Product;
import com.codingmart.ecommerce.repository.CategoryRepository;
import com.codingmart.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository products;
    private final CategoryRepository categories;

    public ProductService(ProductRepository p, CategoryRepository c) {
        products = p;
        categories = c;
    }

    public Product create(ProductRequest r) {
        Product p = new Product();
        apply(p, r);
        return products.save(p);
    }

    public Page<Product> getAll(int page, int size) {
        return products.findAll(PageRequest.of(page, size, Sort.by("id").descending()));
    }

    public Product get(Long id) {
        return products.findById(id).orElseThrow(() -> new NoSuchElementException("Product not found"));
    }

    public Product update(Long id, ProductRequest r) {
        Product p = get(id);
        apply(p, r);
        return products.save(p);
    }

    public void delete(Long id) {
        Product p = get(id);
        products.delete(p);
    }

    public Page<Product> search(String q, int page, int size) {
        return products.findByNameContainingIgnoreCase(q, PageRequest.of(page, size));
    }

    private void apply(Product p, ProductRequest r) {
        p.setName(r.name());
        p.setDescription(r.description());
        p.setPrice(r.price());
        p.setStock(r.stock());
        if (r.categoryId() != null) {
            p.setCategory(categories.findById(r.categoryId()).orElseThrow(() -> new NoSuchElementException("Category not found")));
        }
    }
}
