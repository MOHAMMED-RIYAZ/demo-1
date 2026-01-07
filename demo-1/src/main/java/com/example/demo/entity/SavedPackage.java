package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "saved_package")
public class SavedPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "saved_id")
    private Long savedId;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "package_id", referencedColumnName = "package_id")
    private HolidayPackage holidayPackage;

    @Column(name = "saved_on")
    private LocalDateTime savedOn = LocalDateTime.now();

	public Long getSavedId() {
		return savedId;
	}

	public void setSavedId(Long savedId) {
		this.savedId = savedId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public HolidayPackage getHolidayPackage() {
		return holidayPackage;
	}

	public void setHolidayPackage(HolidayPackage holidayPackage) {
		this.holidayPackage = holidayPackage;
	}

	public LocalDateTime getSavedOn() {
		return savedOn;
	}

	public void setSavedOn(LocalDateTime savedOn) {
		this.savedOn = savedOn;
	}

    // getters & setters
    
    
}




