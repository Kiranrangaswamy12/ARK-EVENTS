package com.arkevents.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.arkevents.backend.model.User;
import com.arkevents.backend.repository.UserRepository;
import com.arkevents.backend.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    // ✅ USER REGISTRATION
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        // 1️⃣ Basic validation
        if (user.getEmail() == null || user.getPassword() == null || user.getName() == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("All fields are required");
        }

        // 2️⃣ Check if email already exists
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already registered");
        }

        // 3️⃣ Save user (role will be USER by default)
        User savedUser = userService.registerUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }
}
