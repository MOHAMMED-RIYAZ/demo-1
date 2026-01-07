package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.SavedPackage;
import com.example.demo.service.PackageService;

@RestController
@RequestMapping("/save")
public class SavePackageController {

    @Autowired
    private PackageService packageService;


    @PostMapping
    public SavedPackage savePackage(
            @RequestParam Long userId,
            @RequestParam Long packageId) {

        return packageService.savePackageForLater(userId, packageId);
    }

  
    @GetMapping
    public List<SavedPackage> getAllSavedPackages() {
        return packageService.getAllSavedPackages();
    }
}


