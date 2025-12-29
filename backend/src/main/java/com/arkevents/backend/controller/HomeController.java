package com.arkevents.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "ARK EVENTS BACKEND IS RUNNING 🎉";
    }
}
