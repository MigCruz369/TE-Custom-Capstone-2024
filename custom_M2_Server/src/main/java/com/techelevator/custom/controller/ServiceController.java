package com.techelevator.custom.controller;

import com.techelevator.custom.dao.JdbcServiceDao;
import com.techelevator.custom.model.Service;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping(path = "/service")
public class ServiceController {
    private final JdbcServiceDao serviceDao;

    public ServiceController(JdbcServiceDao serviceDao){
        this.serviceDao = serviceDao;
    }
    @PreAuthorize("permitAll()")
    @GetMapping(path = "/{id}")
    public Service getServiceById (@PathVariable int id) {
        try {
            return serviceDao.getServiceById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Trouble Retrieving Data! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Service> getAllServices() {
        return serviceDao.allServicesOffered();
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    @PostMapping
    public Service createService (@Valid @RequestBody Service service){
        try {
            return serviceDao.createService(service);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsuccessful Update! " + e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping(path = "/{id}")
    public Service updateService (@PathVariable int id, @Valid @RequestBody Service service){
        try {
            return serviceDao.updateService(id,service);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update Unsuccessful! " + e.getMessage());
        }
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(path = "/{id}")
    public Boolean deleteService (@PathVariable int id) {
        try {
            return serviceDao.deleteService(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.GONE, "Delete Unsuccessful! " + e.getMessage());
        }
    }
}
