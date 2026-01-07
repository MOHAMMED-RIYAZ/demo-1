package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.HolidayPackage;


public interface HolidayPackageRepository
        extends JpaRepository<HolidayPackage, Long> {
}
