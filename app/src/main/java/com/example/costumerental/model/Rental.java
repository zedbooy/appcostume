package com.example.costumerental.model;

import java.util.Date;

/**
 * Model class representing a Rental
 * Tracks who rented a costume and rental duration
 */
public class Rental {
    private Long id;
    private Long costumeId;
    private String renterName;
    private String renterEmail;
    private String renterPhone;
    private String rentalStartDate;
    private String rentalEndDate;
    private int rentalDurationDays;
    private double totalPrice;
    private String status; // active, completed, cancelled
    private String notes;
    private CostumeModel costume; // Nested costume object from API

    // Default constructor
    public Rental() {
    }

    // Constructor with all fields
    public Rental(Long id, Long costumeId, String renterName, String renterEmail,
            String renterPhone, String rentalStartDate, String rentalEndDate,
            int rentalDurationDays, double totalPrice, String status, String notes) {
        this.id = id;
        this.costumeId = costumeId;
        this.renterName = renterName;
        this.renterEmail = renterEmail;
        this.renterPhone = renterPhone;
        this.rentalStartDate = rentalStartDate;
        this.rentalEndDate = rentalEndDate;
        this.rentalDurationDays = rentalDurationDays;
        this.totalPrice = totalPrice;
        this.status = status;
        this.notes = notes;
    }

    // Constructor without ID (for creating new rentals)
    public Rental(Long costumeId, String renterName, String renterEmail,
            String renterPhone, String rentalStartDate, String rentalEndDate,
            int rentalDurationDays, double totalPrice, String status, String notes) {
        this.costumeId = costumeId;
        this.renterName = renterName;
        this.renterEmail = renterEmail;
        this.renterPhone = renterPhone;
        this.rentalStartDate = rentalStartDate;
        this.rentalEndDate = rentalEndDate;
        this.rentalDurationDays = rentalDurationDays;
        this.totalPrice = totalPrice;
        this.status = status;
        this.notes = notes;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Long getCostumeId() {
        return costumeId;
    }

    public String getRenterName() {
        return renterName;
    }

    public String getRenterEmail() {
        return renterEmail;
    }

    public String getRenterPhone() {
        return renterPhone;
    }

    public String getRentalStartDate() {
        return rentalStartDate;
    }

    public String getRentalEndDate() {
        return rentalEndDate;
    }

    public int getRentalDurationDays() {
        return rentalDurationDays;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public CostumeModel getCostume() {
        return costume;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setCostumeId(Long costumeId) {
        this.costumeId = costumeId;
    }

    public void setRenterName(String renterName) {
        this.renterName = renterName;
    }

    public void setRenterEmail(String renterEmail) {
        this.renterEmail = renterEmail;
    }

    public void setRenterPhone(String renterPhone) {
        this.renterPhone = renterPhone;
    }

    public void setRentalStartDate(String rentalStartDate) {
        this.rentalStartDate = rentalStartDate;
    }

    public void setRentalEndDate(String rentalEndDate) {
        this.rentalEndDate = rentalEndDate;
    }

    public void setRentalDurationDays(int rentalDurationDays) {
        this.rentalDurationDays = rentalDurationDays;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setCostume(CostumeModel costume) {
        this.costume = costume;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "id=" + id +
                ", costumeId=" + costumeId +
                ", renterName='" + renterName + '\'' +
                ", rentalDurationDays=" + rentalDurationDays +
                ", status='" + status + '\'' +
                '}';
    }
}
