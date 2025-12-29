package com.arkevents.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arkevents.backend.model.User;
import com.arkevents.backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        user.setRole("USER"); // default role
        return userRepository.save(user);
    }
}
