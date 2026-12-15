package com.codingmart.ecommerce.service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.codingmart.ecommerce.dto.LoginRequest;
import com.codingmart.ecommerce.dto.RegisterRequest;
import com.codingmart.ecommerce.entity.User;
import com.codingmart.ecommerce.exception.UserAlreadyExistsException;
import com.codingmart.ecommerce.repository.UserRepository;

@Service
@Component
public class UserService {

	@Autowired
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository users, PasswordEncoder encoder) {
        this.userRepository = users;
        this.encoder = encoder;
    }

    public User register(RegisterRequest r) {
        if (userRepository.findByEmail(r.email()).isPresent()) {
            throw new UserAlreadyExistsException("Email already registered");
        }
        User u = new User();
        u.setFullName(r.fullName());
        u.setEmail(r.email());
        u.setPassword(encoder.encode(r.password()));

        return userRepository.save(u);
    }

    public Map<String, Object> login(LoginRequest r) {
        User u = userRepository.findByEmail(r.email()).orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        if (!encoder.matches(r.password(), u.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return Map.of("message", "Login successful", "userId", u.getId(), "email", u.getEmail(), "role", u.getRole());
    }

    public User getProfile(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("User not found"));
    }
    
    public List<User> getAllUser(){
    	
    	return userRepository.findAll();
    	
    }
    
    public User UpdateName(Long id,String fullName) {
    	User u = getProfile(id);
    	u.setFullName(fullName);
    	return userRepository.save(u);
    }
    
}
