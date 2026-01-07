package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.OptionalActivity;
import com.example.demo.repository.OptionalActivityRepository;

@RestController
@RequestMapping("/activities")
public class OptionalActivityController {

    @Autowired
    private OptionalActivityRepository repo;

    @PostMapping
    public OptionalActivity add(@RequestBody OptionalActivity a) {
        return repo.save(a);
    }
}
