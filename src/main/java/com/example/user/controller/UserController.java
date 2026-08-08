package com.example.user.controller;

import org.springframework.web.bind.annotation.*;
import com.example.user.service.UserService;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;
import com.example.user.model.User;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }
}