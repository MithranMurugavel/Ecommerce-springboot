package com.codingmart.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingmart.ecommerce.dto.LoginRequest;
import com.codingmart.ecommerce.dto.RegisterRequest;
import com.codingmart.ecommerce.dto.UserUpdateRequestDTO;
import com.codingmart.ecommerce.entity.User;
import com.codingmart.ecommerce.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	
	@Autowired
    private final UserService service;
	
    public UserController(UserService s) {	
        service = s;
    }
    
    @GetMapping
    public List<User> getAllUser() {
    	 return service.getAllUser(); 
    }
    @PostMapping("/register")
    public Map<String, Object> register(@Valid @RequestBody RegisterRequest r) {
        User u = service.register(r);
        return Map.of("id", u.getId(), "email", u.getEmail(), "message", "Registered");
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest r) {
        return service.login(r);
    }

    @GetMapping("/{id}")
    public User profile(@PathVariable Long id) {
        return service.getProfile(id);
    }
    
    @PatchMapping("/{id}")
    public User UpdateName(@PathVariable Long id, @RequestBody UserUpdateRequestDTO request) {
    	return service.UpdateName(id,request.fullName());
    	 
    }
    
}
