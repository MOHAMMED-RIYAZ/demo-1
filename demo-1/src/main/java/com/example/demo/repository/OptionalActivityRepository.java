package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.OptionalActivity;

public interface OptionalActivityRepository
        extends JpaRepository<OptionalActivity, Long> {
}
