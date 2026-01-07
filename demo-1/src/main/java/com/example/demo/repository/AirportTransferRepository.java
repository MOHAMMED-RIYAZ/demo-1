package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.AirportTransfer;

public interface AirportTransferRepository extends JpaRepository<AirportTransfer, Long> {
}
