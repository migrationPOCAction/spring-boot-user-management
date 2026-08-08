package com.example.user.controller;

import org.springframework.web.bind.annotation.*;
import com.example.user.service.UserService;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;
import com.example.user.model.User;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    // Other CRUD methods
}