package com.techelevator.custom.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Objects;

public class Estimate {
    @NotNull
    @Min(value = 1, message = "Estimate ID should be greater than 0!")
    private int estimateID;
    @NotNull
    @Min(value = 1, message = "User ID should be greater than 0!")
    private int userID;
    @NotNull
    @Min(value = 1, message = "Service ID should be greater than 0!")
    private int serviceID;
    @NotNull
    @Min(value = 1, message = "Vehicle ID should be greater than 0!")
    private int vehicleID;
    @NotNull(message = "Date must be in \"yyyy-MM-dd\" format!")
    private LocalDate serviceDate;
    @Min(value = 75, message = "Order value must be greater than $75!")
    private double laborCost;

    public Estimate() {

    }

    public Estimate(int estimateID, int userID, int serviceID, int vehicleID, LocalDate serviceDate, double laborCost) {
        this.estimateID = estimateID;
        this.userID = userID;
        this.serviceID = serviceID;
        this.vehicleID = vehicleID;
        this.serviceDate = serviceDate;
        this.laborCost = laborCost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estimate estimate = (Estimate) o;
        return estimateID == estimate.estimateID && userID == estimate.userID && serviceID == estimate.serviceID && vehicleID == estimate.vehicleID && Double.compare(laborCost, estimate.laborCost) == 0 && Objects.equals(serviceDate, estimate.serviceDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(estimateID, userID, serviceID, vehicleID, serviceDate, laborCost);
    }

    @Override
    public String toString() {
        return "Estimate{" +
                "estimateID=" + estimateID +
                ", userID=" + userID +
                ", serviceID=" + serviceID +
                ", vehicleID=" + vehicleID +
                ", serviceDate=" + serviceDate +
                ", laborCost=" + laborCost +
                '}';
    }

    public int getEstimateID() {
        return estimateID;
    }

    public void setEstimateID(int estimateID) {
        this.estimateID = estimateID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getServiceID() {
        return serviceID;
    }

    public void setServiceID(int serviceID) {
        this.serviceID = serviceID;
    }

    public int getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(int vehicleID) {
        this.vehicleID = vehicleID;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public double getLaborCost() {
        return laborCost;
    }

    public void setLaborCost(double laborCost) {
        this.laborCost = laborCost;
    }
}