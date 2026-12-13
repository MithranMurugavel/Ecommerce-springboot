package com.codingmart.ecommerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingmart.ecommerce.entity.PurchaseOrder;
import com.codingmart.ecommerce.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService s) {
        service = s;
    }

    @PostMapping("/checkout/{userId}")
    public PurchaseOrder checkout(@PathVariable Long userId) {
        return service.place(userId);
    }

    @GetMapping("/user/{userId}")
    public List<PurchaseOrder> mine(@PathVariable Long userId) {
        return service.mine(userId);
    }

    @GetMapping("/{orderId}/user/{userId}")
    public PurchaseOrder detail(@PathVariable Long orderId, @PathVariable Long userId) {
        return service.detail(orderId, userId);
    }

    @PutMapping("/{orderId}/cancel/{userId}")
    public PurchaseOrder cancel(@PathVariable Long orderId, @PathVariable Long userId) {
        return service.cancel(orderId, userId);
    }
}
