package com.codingmart.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codingmart.ecommerce.dto.CartRequest;
import com.codingmart.ecommerce.entity.CartItem;
import com.codingmart.ecommerce.service.CartService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService s) {
        service = s;
    }

    @PostMapping("/items")
    public CartItem add(@Valid @RequestBody CartRequest r) {
        return service.add(r);
    }

    @GetMapping("/{userId}")
    public List<CartItem> view(@PathVariable Long userId) {
        return service.view(userId);
    }

    @PutMapping("/items/{itemId}")
    public CartItem update(@PathVariable Long itemId, @RequestParam Integer quantity) {
        return service.update(itemId, quantity);
    }

    @DeleteMapping("/items/{itemId}")
    public Map<String, String> remove(@PathVariable Long itemId) {
        service.remove(itemId);
        return Map.of("message", "Cart item removed");
    }
}

