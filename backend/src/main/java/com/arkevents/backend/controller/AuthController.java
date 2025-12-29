package com.arkevents.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.arkevents.backend.model.User;
import com.arkevents.backend.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public User login(@RequestBody User loginData) {
        User user = userRepository.findByEmailAndPassword(
                loginData.getEmail(),
                loginData.getPassword()
        );

        if (user == null) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }
}
