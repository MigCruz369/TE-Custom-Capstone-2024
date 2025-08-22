package com.techelevator.custom.dao;

import com.techelevator.custom.model.Vehicle;

import java.util.List;

public interface VehicleDao {
    Vehicle getVehicleById(int vehicleId);

    List<Vehicle> getAllVehicles();

    List<Vehicle> getVehiclesByUserId(int userId);

    List<Vehicle> getVehiclesByType(String vehicleType);

    Vehicle createVehicle(Vehicle vehicle);

    Vehicle updateVehicle(int vehicleId, Vehicle vehicle);

    Boolean deleteVehicle(int vehicleId);
}
