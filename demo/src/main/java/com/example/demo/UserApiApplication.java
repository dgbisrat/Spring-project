package com.example.demo;
// This is the main application class that bootstraps the Spring Boot application. this used to be in the root package "com.group3.userapi" but we moved it to "com.example.demo" to match the new package structure.

import org.springframework.boot.SpringApplication;
// We import SpringApplication to run our application
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserApiApplication.class, args);
    }
}