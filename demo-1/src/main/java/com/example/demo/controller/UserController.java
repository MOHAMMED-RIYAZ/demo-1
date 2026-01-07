package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

 
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

  
    @GetMapping
    public Iterable<User> getAllUsers() {
        return userRepository.findAll();
    }
}


