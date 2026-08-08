package com.example.user.service;

import org.springframework.stereotype.Service;
import com.example.user.model.User;
import org.springframework.dao.DataIntegrityViolationException;

@Service
public class UserService {

    public User createUser(User user) {
        try {
            // Implement logic to save user
            return user;
        } catch (DataIntegrityViolationException e) {
            // Handle exception
            throw new RuntimeException("User already exists");
        }
    }
    // Other service methods
}