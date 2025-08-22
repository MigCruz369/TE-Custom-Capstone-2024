package com.techelevator.custom.dao;

import java.util.ArrayList;
import java.util.List;

import com.techelevator.custom.exception.DaoException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import com.techelevator.custom.model.User;

import javax.sql.DataSource;

@Component
public class JdbcUserDao implements UserDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcUserDao(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public User getUserById(int userId) {

        User user = null;
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                user = mapRowToUser(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }

    @Override
    public List<User> getUsers() {

        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                User user = mapRowToUser(results);
                users.add(user);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return users;
    }

    @Override
    public User getUserByUsername(String username) {

        if (username == null) {
            username = "";
        }
        User user = null;
        String sql = "SELECT * FROM users WHERE username = ?";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, username);
            if (results.next()) {
                user = mapRowToUser(results);
            }
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }
    @Override
    public User createUser(User newUser) {

        User user = null;
        String insertUserSql = "INSERT INTO users " +
                "(username, password_hash, role, full_name, phone_number, email, street_address, city, state, zip_code) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? ) " +
                "RETURNING user_id";

        if (newUser.getHashedPassword() == null) {
            throw new DaoException("User cannot be created with null password");
        }
        try {
            String passwordHash = new BCryptPasswordEncoder().encode(newUser.getHashedPassword());

            Integer userId = jdbcTemplate.queryForObject(insertUserSql, int.class,
                    newUser.getUsername(), passwordHash, newUser.getRole(),newUser.getFullName(),newUser.getPhoneNumber(),newUser.getEmail(),newUser.getStreetAddress(),newUser.getCity(),newUser.getState(),newUser.getZipCode());
            user =  getUserById(userId);
        }
        catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return user;
    }

    @Override
    public User updateUser(int id, User user) {
        try {
            String sql = "UPDATE users SET username = ?, password_hash = ?, role = ?, full_name = ?, phone_number = ?, email = ?, street_address = ?, city = ?, state = ?, zip_code = ? WHERE user_id = ?;";
            int rowsAffected = jdbcTemplate.update(sql, user.getUsername(), user.getHashedPassword(), user.getRole(), user.getFullName(), user.getPhoneNumber(), user.getEmail(), user.getStreetAddress(), user.getCity(), user.getState(), user.getZipCode(), id);
            if (rowsAffected == 0) {
                throw new DaoException("No changes were made!");
            }
            user.setId(id);
            return getUserById(id);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public boolean deleteUser(int id) {
        try {
            String sqlFk1 = "DELETE FROM estimate WHERE user_id = ?;";
            jdbcTemplate.update(sqlFk1, id);
            String sqlFk2 = "DELETE FROM vehicle WHERE user_id = ?;";
            jdbcTemplate.update(sqlFk2, id);
            String sqlDelete = "DELETE FROM users WHERE user_id = ?;";
            int rowsAffected = jdbcTemplate.update(sqlDelete, id);
            if (rowsAffected == 1) {
                return true;
            }
            return false;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    private User mapRowToUser(SqlRowSet rs) {
        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setHashedPassword(rs.getString("password_hash"));
        user.setRole(rs.getString("role"));
        user.setFullName(rs.getString("full_name"));
        user.setPhoneNumber(rs.getString("phone_number"));
        user.setEmail(rs.getString("email"));
        user.setStreetAddress(rs.getString("street_address"));
        user.setCity(rs.getString("city"));
        user.setState(rs.getString("state"));
        user.setZipCode(rs.getString("zip_code"));
        return user;
    }
}
