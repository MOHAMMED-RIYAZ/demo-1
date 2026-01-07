package com.example.demo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "optional_activity")
public class OptionalActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Long activityId;

    @Column(name = "activity_name")
    private String activityName;

    @Column(name = "description")
    private String description;

    @Column(name = "activity_price")
    private double activityPrice;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private HolidayPackage holidayPackage;

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getActivityPrice() {
        return activityPrice;
    }

    public void setActivityPrice(double activityPrice) {
        this.activityPrice = activityPrice;
    }

    public HolidayPackage getHolidayPackage() {
        return holidayPackage;
    }

    public void setHolidayPackage(HolidayPackage holidayPackage) {
        this.holidayPackage = holidayPackage;
    }
}

