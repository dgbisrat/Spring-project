package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository  // ← This tells Spring "I am the database layer!"
public class UserRepository {
    
    // This is the "database" (in-memory for learning)
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    // DATABASE OPERATION: Save a user
    public User save(User user) {
        Long newId = idGenerator.getAndIncrement();
        user.setId(newId);
        users.add(user);
        return user;
    }
    
    // DATABASE OPERATION: Find all users
    public List<User> findAll() {
        return new ArrayList<>(users);
    }
    
    // DATABASE OPERATION: Find user by ID
    public User findById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    // DATABASE OPERATION: Update a user
    public User update(Long id, User updatedUser) {
        User existingUser = findById(id);
        if (existingUser != null) {
            existingUser.setName(updatedUser.getName());
            existingUser.setEmail(updatedUser.getEmail());
            return existingUser;
        }
        return null;
    }
    
    // DATABASE OPERATION: Delete a user
    public boolean deleteById(Long id) {
        User user = findById(id);
        if (user != null) {
            users.remove(user);
            return true;
        }
        return false;
    }
}