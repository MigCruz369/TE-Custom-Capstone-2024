package com.techelevator.custom.dao;

import com.techelevator.custom.model.User;
import java.util.List;

public interface UserDao {

    List<User> getUsers();

    User getUserById(int userId);

    User getUserByUsername(String username);
    User createUser(User newUser);
    User updateUser(int id, User user);
    boolean deleteUser(int id);
}
