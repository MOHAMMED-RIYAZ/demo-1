package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class PackageService {

    private static final Logger log = LoggerFactory.getLogger(PackageService.class);

    @Autowired
    private HolidayPackageRepository holidayPackageRepository;
    @Autowired
    private OptionalActivityRepository optionalActivityRepository;
    @Autowired
    private AirportTransferRepository airportTransferRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private SavedPackageRepository savedPackageRepository;

    public HolidayPackage createPackage(HolidayPackage pkg) {
        log.info("Creating holiday package: {}", pkg.getPackageName());
        return holidayPackageRepository.save(pkg);
    }

    public List<HolidayPackage> getAllPackages() {
        log.debug("Fetching all holiday packages");
        return holidayPackageRepository.findAll();
    }

    public OptionalActivity addActivity(Long packageId, OptionalActivity activity) {
        log.info("Adding activity '{}' to package {}", activity.getActivityName(), packageId);

        HolidayPackage pkg = holidayPackageRepository.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package ID not found: " + packageId));

        activity.setHolidayPackage(pkg);
        return optionalActivityRepository.save(activity);
    }

    public AirportTransfer addTransfer(Long packageId, AirportTransfer transfer) {
        log.info("Adding airport transfer '{}' to package {}", transfer.getTransferType(), packageId);

        HolidayPackage pkg = holidayPackageRepository.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package ID not found: " + packageId));

        transfer.setHolidayPackage(pkg);
        return airportTransferRepository.save(transfer);
    }

    public SavedPackage savePackageForLater(Long userId, Long packageId) {
        log.info("Saving package {} for user {}", packageId, userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        HolidayPackage hp = holidayPackageRepository.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found: " + packageId));

        SavedPackage sp = new SavedPackage();
        sp.setUser(user);
        sp.setHolidayPackage(hp);
        return savedPackageRepository.save(sp);
    }

    public List<SavedPackage> getAllSavedPackages() {
        log.debug("Fetching all saved packages");
        return savedPackageRepository.findAll();
    }
}