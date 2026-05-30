package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController  // ← "I am a Controller (the cashier)!"
@RequestMapping("/api/users")  // ← All URLs start with /api/users
public class UserController {
    
    private final UserService userService;  // ← Dependency Injection in action!
    
    // Constructor Injection (BEST PRACTICE)
    public UserController(UserService userService) {
        this.userService = userService;  // ← Spring GIVES us the service
        // We DO NOT use "new UserService()" here!
    }
    
    // CREATE - POST /api/users
    // Demonstrates: POST method, @RequestBody for JSON conversion
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }
    
    // READ all - GET /api/users
    // Demonstrates: GET method
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    // READ one - GET /api/users/1
    // Demonstrates: GET method with path variable
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    // UPDATE - PUT /api/users/1
    // Demonstrates: PUT method, @RequestBody, @PathVariable
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    // DELETE - DELETE /api/users/1
    // Demonstrates: DELETE method, @PathVariable
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}