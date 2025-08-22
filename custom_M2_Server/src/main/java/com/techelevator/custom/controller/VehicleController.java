package com.techelevator.custom.controller;

import com.techelevator.custom.dao.JdbcVehicleDao;
import com.techelevator.custom.model.Vehicle;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(path = "/vehicle")
public class VehicleController {
    private final JdbcVehicleDao jdbcVehicleDao;

    public VehicleController(JdbcVehicleDao jdbcVehicleDao) {
        this.jdbcVehicleDao = jdbcVehicleDao;
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping(path = "/{id}")
    public Vehicle getVehicleById(@PathVariable int id) {
        try {
            return jdbcVehicleDao.getVehicleById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle Not Found! " + e.getCause());
        }
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Vehicle> getVehicleFilters(@RequestParam(defaultValue = "0") int userId, @RequestParam(defaultValue = "") String vehicleType) {
        try {
            if (userId > 0 && !vehicleType.isBlank()) {
                List<Vehicle> usersVehicles = jdbcVehicleDao.getVehiclesByUserId(userId);
                for (Vehicle vehicle : usersVehicles) {
                    if (vehicle.getVehicleType().equals(vehicleType)) {
                        List<Vehicle> specificUserVehicle = new ArrayList<>();
                        specificUserVehicle.add(vehicle);
                        return specificUserVehicle;
                    }
                }
            } else if (userId > 0 && vehicleType.isBlank()) {
                return jdbcVehicleDao.getVehiclesByUserId(userId);
            } else if (!vehicleType.isBlank() && userId == 0) {
                return jdbcVehicleDao.getVehiclesByType(vehicleType);
            }
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Trouble Retrieving Data! " + e.getMessage());
        }
        return jdbcVehicleDao.getAllVehicles();
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Vehicle createVehicle(@Valid @RequestBody Vehicle vehicle) {
        try {
            return jdbcVehicleDao.createVehicle(vehicle);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error Creating Vehicle!" + e.getMessage());
        }
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping(path = "/{id}")
    public Vehicle updateVehicle(@PathVariable int id,@Valid @RequestBody Vehicle vehicle) {
        try {
            return jdbcVehicleDao.updateVehicle(id, vehicle);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update Unsuccessful! " + e.getMessage());
        }
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(path = "/{id}")
    public Boolean deleteVehicle(@PathVariable int id) {
        try {
            return jdbcVehicleDao.deleteVehicle(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.GONE, "Delete Unsuccessful! " + e.getMessage());
        }
    }
}
