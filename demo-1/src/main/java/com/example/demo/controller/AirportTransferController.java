package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.AirportTransfer;
import com.example.demo.repository.AirportTransferRepository;

@RestController
@RequestMapping("/transfers")
public class AirportTransferController {

    @Autowired
    private AirportTransferRepository repo;

    @PostMapping
    public AirportTransfer add(@RequestBody AirportTransfer t) {
        return repo.save(t);
    }
}
