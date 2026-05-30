package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;  // ← NEW import
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    
    private final UserRepository userRepository;  // ← NOW using Repository
    
    // Constructor injection for Repository
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    // BUSINESS LOGIC: Create user (with validation)
    public User createUser(User user) {
        // BUSINESS RULE: Name cannot be empty
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        // BUSINESS RULE: Email must contain @
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        
        // Delegate database work to Repository
        return userRepository.save(user);
    }
    
    // BUSINESS LOGIC: Get all users
    public List<User> getAllUsers() {
        // No business rules here, just delegate
        return userRepository.findAll();
    }
    
    // BUSINESS LOGIC: Get user by ID
    public User getUserById(Long id) {
        // BUSINESS RULE: ID cannot be null
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        
        return userRepository.findById(id);
    }
    
    // BUSINESS LOGIC: Update user
    public User updateUser(Long id, User user) {
        // BUSINESS RULE: Check if user exists first
        User existingUser = userRepository.findById(id);
        if (existingUser == null) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        
        // BUSINESS RULE: Name cannot be empty on update
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        return userRepository.update(id, user);
    }
    
    // BUSINESS LOGIC: Delete user
    public boolean deleteUser(Long id) {
        // BUSINESS RULE: Check if user exists first
        User existingUser = userRepository.findById(id);
        if (existingUser == null) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        
        return userRepository.deleteById(id);
    }
}