package com.example.user.service;

import org.springframework.stereotype.Service;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        // Refactored logic to save user through repository
        return userRepository.save(user);
    }
    // Other service methods
}