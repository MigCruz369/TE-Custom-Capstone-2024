package com.techelevator.custom.controller;

import com.techelevator.custom.dao.JdbcEstimateDao;
import com.techelevator.custom.model.Estimate;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping (path = "/estimate")
public class EstimateController {
    private final JdbcEstimateDao jdbcEstimateDao;
    public EstimateController(JdbcEstimateDao jdbcEstimateDao){
        this.jdbcEstimateDao = jdbcEstimateDao;
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping (path = "/{id}")
    public Estimate getEstimateById (@PathVariable int id){
        try {
            return jdbcEstimateDao.getEstimateById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Estimate Not Found! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Estimate> getEstimatesFilters(@RequestParam (defaultValue = "0") int vehicleId, @RequestParam (defaultValue = "0") int userId, @RequestParam(defaultValue = "1995-01-01") String from, @RequestParam(defaultValue = "3000-12-30") String to){
        LocalDate today = LocalDate.now();
        LocalDate startDate = LocalDate.parse(from);
        LocalDate endDate = LocalDate.parse(to);
        try {
            if (vehicleId > 0){
                return jdbcEstimateDao.getEstimatesByVehicleId(vehicleId);
            } else if (userId > 0){
                return jdbcEstimateDao.getEstimatesByUserId(userId);
            }else if (startDate.isEqual(today)){
                return jdbcEstimateDao.getEstimatesWithinServiceDateRange(startDate,today);
            } else if(startDate.isBefore(today) && endDate.isAfter(startDate)) {
                return jdbcEstimateDao.getEstimatesWithinServiceDateRange(startDate,endDate);
            } else {
                return jdbcEstimateDao.getAllEstimates();
            }
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Trouble Retrieving Data! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Estimate createEstimate(@Valid @RequestBody Estimate estimate){
        try {
            return jdbcEstimateDao.createEstimate(estimate);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error Generating Estimate! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping (path = "/{id}")
    public Estimate updateEstimate(@PathVariable int id, @Valid @RequestBody Estimate estimate){
        try {
            return jdbcEstimateDao.updateEstimate(id, estimate);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update Unsuccessful! " + e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping (path = "/{id}")
    public Boolean deleteEstimate(@PathVariable int id){
        try {
            return jdbcEstimateDao.deleteEstimate(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.GONE, "Delete Unsuccessful! " + e.getMessage());
        }
    }
}
