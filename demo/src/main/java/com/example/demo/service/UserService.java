package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service  // ← This tells Spring "I am a Service (the kitchen)!"
public class UserService {
    
    // In-memory "database" (for demonstration)
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    // CREATE - Add a new user
    public User createUser(User user) {
        Long newId = idGenerator.getAndIncrement();
        user.setId(newId);
        users.add(user);
        return user;
    }
    
    // READ all - Get all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users);  // Return a copy to protect data
    }
    
    // READ one - Get user by ID
    public User getUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);  // Returns null if not found
    }
    
    // UPDATE - Replace an existing user
    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        if (existingUser != null) {
            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            return existingUser;
        }
        return null;
    }
    
    // DELETE - Remove a user
    public boolean deleteUser(Long id) {
        User user = getUserById(id);
        if (user != null) {
            users.remove(user);
            return true;
        }
        return false;
    }
}