package com.techelevator.custom.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class Vehicle {
    @NotNull
    @Min(value = 1, message = "Vehicle ID should be greater than 0!")
    private int vehicleID;
    @NotNull
    @Min(value = 1, message = "User ID should be greater than 0!")
    private int userID;
    @NotBlank (message = "Please provide a valid vehicle type.")
    private String vehicleType;

    public Vehicle(){

    }

    public Vehicle(int vehicleID, int userID, String vehicleType) {
        this.vehicleID = vehicleID;
        this.userID = userID;
        this.vehicleType = vehicleType;

    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleID=" + vehicleID +
                ", userID=" + userID +
                ", vehicleType='" + vehicleType + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return vehicleID == vehicle.vehicleID && userID == vehicle.userID && Objects.equals(vehicleType, vehicle.vehicleType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleID, userID, vehicleType);
    }

    public int getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(int vehicleID) {
        this.vehicleID = vehicleID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

}
