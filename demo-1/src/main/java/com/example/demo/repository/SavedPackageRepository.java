package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.SavedPackage;

public interface SavedPackageRepository
        extends JpaRepository<SavedPackage, Long> {
}
