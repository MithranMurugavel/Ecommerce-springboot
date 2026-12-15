package com.codingmart.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.codingmart.ecommerce.entity.CartItem;
import com.codingmart.ecommerce.entity.OrderItem;
import com.codingmart.ecommerce.entity.Product;
import com.codingmart.ecommerce.entity.PurchaseOrder;
import com.codingmart.ecommerce.entity.User;
import com.codingmart.ecommerce.repository.CartItemRepository;
import com.codingmart.ecommerce.repository.OrderItemRepository;
import com.codingmart.ecommerce.repository.ProductRepository;
import com.codingmart.ecommerce.repository.PurchaseOrderRepository;
import com.codingmart.ecommerce.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final UserRepository users;
    private final CartItemRepository carts;
    private final ProductRepository products;
    private final PurchaseOrderRepository orders;
    private final OrderItemRepository items;

    public OrderService(UserRepository u, CartItemRepository c, ProductRepository p, PurchaseOrderRepository o, OrderItemRepository i) {
        users = u;
        carts = c;
        products = p;
        orders = o;
        items = i;
    }

    @Transactional
    public PurchaseOrder place(Long userId) throws Exception {
        User user = users.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
        List<CartItem> cart = carts.findByUserId(userId);
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem ci : cart) {
            Product p = products.findById(ci.getProduct().getId()).orElseThrow();
            if (p.getStock() < ci.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for " + p.getName());
            
            }total = total.add(p.getPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
        }
        PurchaseOrder order = new PurchaseOrder();
        order.setUser(user);
        order.setTotalAmount(total);
        order = orders.save(order);
        for (CartItem ci : cart) {
            Product p = products.findById(ci.getProduct().getId()).orElseThrow(()-> new Exception("Product not found"));
            p.setStock(p.getStock() - ci.getQuantity());
            products.save(p);
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(p);
            oi.setQuantity(ci.getQuantity());
            oi.setUnitPrice(p.getPrice());
            items.save(oi);
        }
        carts.deleteAll(cart);
        return order;
    }

    public List<PurchaseOrder> mine(Long userId) {
        return orders.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public PurchaseOrder detail(Long orderId, Long userId) {
        return orders.findByIdAndUserId(orderId, userId).orElseThrow(() -> new NoSuchElementException("Order not found"));
    }

    @Transactional
    public PurchaseOrder cancel(Long orderId, Long userId) {
        PurchaseOrder o = detail(orderId, userId);
        if (!"PLACED".equals(o.getStatus())) {
            throw new IllegalArgumentException("Only placed orders can be cancelled");
        }
        o.setStatus("CANCELLED");
        return orders.save(o);
    }
}
