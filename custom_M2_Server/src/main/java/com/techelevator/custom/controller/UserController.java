package com.techelevator.custom.controller;

import com.techelevator.custom.dao.JdbcUserDao;
import com.techelevator.custom.model.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

@CrossOrigin
@RestController
@RequestMapping(path = "/users")

public class UserController {
    private final JdbcUserDao userDao;
    public UserController (JdbcUserDao jdbcUserDao) {
       userDao = jdbcUserDao;
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List <User> getUserList(){
        try {
            return userDao.getUsers();
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Trouble Retrieving Data! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping(path = "/{id}")
    public User getUserById(@PathVariable int id){
        try {
            return userDao.getUserById(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found! " + e.getMessage());
        }
    }

    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public User createUser(@Valid @RequestBody User user){
        try {
            return userDao.createUser(user);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error Creating User! " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping (path = "/{id}")
    public User updateUser(@PathVariable int id, @Valid @RequestBody User user){
        try {
            return userDao.updateUser(id,user);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update Unsuccessful " + e.getMessage());
        }
    }
    @PreAuthorize("permitAll()")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping (path = "/{id}")
    public Boolean deleteUser(@PathVariable int id){
        try {
            return userDao.deleteUser(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.GONE, "Delete Unsuccessful! " + e.getMessage());
        }
    }
}
