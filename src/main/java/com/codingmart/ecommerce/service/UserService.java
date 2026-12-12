package com.codingmart.ecommerce.service;

import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.codingmart.ecommerce.dto.RegisterRequest;
import com.codingmart.ecommerce.dto.LoginRequest;
import com.codingmart.ecommerce.repository.UserRepository;
@Service
public class UserService {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public UserService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public User register(RegisterRequest r) {
        if (users.findByEmail(r.email()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        User u = new User();
        u.setFullName(r.fullName());
        u.setEmail(r.email());
        u.setPassword(encoder.encode(r.password()));
        return users.save(u);
    }

    public Map<String, Object> login(LoginRequest r) {
        User u = users.findByEmail(r.email()).orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        if (!encoder.matches(r.password(), u.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return Map.of("message", "Login successful", "userId", u.getId(), "email", u.getEmail(), "role", u.getRole());
    }

    public User getProfile(Long id) {
        return users.findById(id).orElseThrow(() -> new NoSuchElementException("User not found"));
    }
}
