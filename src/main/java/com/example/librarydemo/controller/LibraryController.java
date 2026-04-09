package com.example.librarydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }
}
