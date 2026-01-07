package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.HolidayPackage;
import com.example.demo.repository.HolidayPackageRepository;

@RestController
@RequestMapping("/packages")
public class HolidayPackageController {

    @Autowired
    private HolidayPackageRepository repo;

    @PostMapping
    public HolidayPackage create(@RequestBody HolidayPackage p) {
        return repo.save(p);
    }

    @GetMapping
    public List<HolidayPackage> getAll() {
        return repo.findAll();
    }
}
