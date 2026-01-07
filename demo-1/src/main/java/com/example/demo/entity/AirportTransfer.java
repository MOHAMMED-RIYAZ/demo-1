package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "airport_transfer")
public class AirportTransfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transfer_id")
    private Long transferId;

    @Column(name = "transfer_type")
    private String transferType;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "transfer_price")
    private double transferPrice;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private HolidayPackage holidayPackage;

    public Long getTransferId() {
        return transferId;
    }

    public void setTransferId(Long transferId) {
        this.transferId = transferId;
    }

    public String getTransferType() {
        return transferType;
    }

    public void setTransferType(String transferType) {
        this.transferType = transferType;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public double getTransferPrice() {
        return transferPrice;
    }

    public void setTransferPrice(double transferPrice) {
        this.transferPrice = transferPrice;
    }

    public HolidayPackage getHolidayPackage() {
        return holidayPackage;
    }

    public void setHolidayPackage(HolidayPackage holidayPackage) {
        this.holidayPackage = holidayPackage;
    }
}


