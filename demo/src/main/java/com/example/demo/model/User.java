package com.example.demo.model;

public class User {
    private Long id;
    private String name;
    private String email;
    
    // Constructor (for creating new users without ID)
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // Constructor (for creating users with ID)
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    // Default constructor (required for JSON conversion)
    public User() {
    }
    
    // GETTERS and SETTERS (REQUIRED for JSON to work!)
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}