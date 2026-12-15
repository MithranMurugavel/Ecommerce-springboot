package com.codingmart.ecommerce.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codingmart.ecommerce.dto.CartRequest;
import com.codingmart.ecommerce.entity.CartItem;
import com.codingmart.ecommerce.entity.Product;
import com.codingmart.ecommerce.entity.User;
import com.codingmart.ecommerce.repository.CartItemRepository;
import com.codingmart.ecommerce.repository.ProductRepository;
import com.codingmart.ecommerce.repository.UserRepository;

@Service
public class CartService {
    private final CartItemRepository carts;
    private final UserRepository users;
    private final ProductRepository products;

    public CartService(CartItemRepository c, UserRepository u, ProductRepository p) {
        carts = c;
        users = u;
        products = p;
    }

    @Transactional
    public CartItem add(CartRequest r) {
        User u = users.findById(r.userId()).orElseThrow(() -> new NoSuchElementException("User not found"));
        Product p = products.findById(r.productId()).orElseThrow(() -> new NoSuchElementException("Product not found"));
        if (p.getStock() < r.quantity())
            throw new IllegalArgumentException("Insufficient stock");
        CartItem item = carts.findByUserIdAndProductId(u.getId(), p.getId()).orElseGet(CartItem::new);
        item.setUser(u);
        item.setProduct(p);
        item.setQuantity((item.getQuantity() == null ? 0 : item.getQuantity()) + r.quantity());
        if (item.getQuantity() > p.getStock())
            throw new IllegalArgumentException("Requested quantity exceeds stock");
        return carts.save(item);
    }

    public List<CartItem> view(Long userId) {
        return carts.findByUserId(userId);
    }

    @Transactional
    public CartItem update(Long itemId, Integer quantity) {
        if (quantity < 1)
            throw new IllegalArgumentException("Quantity must be at least 1");
        CartItem item = carts.findById(itemId).orElseThrow(() -> new NoSuchElementException("Cart item not found"));
        if (quantity > item.getProduct().getStock())
            throw new IllegalArgumentException("Insufficient stock");
        item.setQuantity(quantity);
        return carts.save(item);
    }

    public void remove(Long itemId) {
        carts.delete(carts.findById(itemId).orElseThrow(() -> new NoSuchElementException("Cart item not found")));
    }
}