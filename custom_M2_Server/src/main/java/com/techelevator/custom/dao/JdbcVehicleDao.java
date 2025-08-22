package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.model.Vehicle;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcVehicleDao implements VehicleDao{
    private final JdbcTemplate jdbcTemplate;

    public JdbcVehicleDao(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Vehicle getVehicleById(int vehicleId) {
        try {
            String sql = "SELECT * FROM vehicle WHERE vehicle_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, vehicleId);
            if (rs.next()) {
                Vehicle vehicle = mapRowToVehicle(rs);
                return vehicle;
            }
            return null;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        try {
            List<Vehicle> allVehicles = new ArrayList<>();
            String sql = "SELECT * FROM vehicle;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql);
            while (rs.next()) {
                Vehicle vehicle = mapRowToVehicle(rs);
                allVehicles.add(vehicle);
            }
            return allVehicles;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    public List<Vehicle> getVehiclesByUserId(int userId) {
        try {
            List<Vehicle> vehiclesByUser = new ArrayList<>();
            String sql = "SELECT * FROM vehicle WHERE user_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, userId);
            while (rs.next()) {
                Vehicle vehicle = mapRowToVehicle(rs);
                vehiclesByUser.add(vehicle);
            }
            return vehiclesByUser;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Vehicle> getVehiclesByType(String vehicleType) {
        try {
            List<Vehicle> vehiclesByType = new ArrayList<>();
            String sql = "SELECT * FROM vehicle WHERE vehicle_type = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, vehicleType);
            while (rs.next()) {
                Vehicle vehicle = mapRowToVehicle(rs);
                vehiclesByType.add(vehicle);
            }
            return vehiclesByType;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {
        try {
            String sql = "INSERT INTO vehicle (user_id,vehicle_type) " +
                    "VALUES (?,?) RETURNING vehicle_id;";
            int vehicleId = jdbcTemplate.queryForObject(sql, int.class, vehicle.getUserID(), vehicle.getVehicleType());
            return getVehicleById(vehicleId);
        } catch (DataAccessException | NullPointerException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Vehicle updateVehicle(int vehicleId, Vehicle vehicle) {
        try {
            String sql = "UPDATE vehicle SET user_id = ?,vehicle_type = ? WHERE vehicle_id = ?;";
            int rowsAffected = jdbcTemplate.update(sql, vehicle.getUserID(), vehicle.getVehicleType(), vehicleId);
            if (rowsAffected == 0) {
                throw new DaoException("No changes were made!");
            }
            return getVehicleById(vehicleId);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Boolean deleteVehicle(int vehicleId) {
        try {
            String sqlFk1 = "DELETE FROM estimate WHERE vehicle_id = ?;";
            jdbcTemplate.update(sqlFk1, vehicleId);
            String sqlDelete = "DELETE FROM vehicle WHERE vehicle_id = ?;";
            int rowsAffected = jdbcTemplate.update(sqlDelete, vehicleId);
            if (rowsAffected != 0) {
                return true;
            }
            return false;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    private static Vehicle mapRowToVehicle (SqlRowSet rs){
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleID(rs.getInt("vehicle_id"));
        vehicle.setUserID(rs.getInt("user_id"));
        vehicle.setVehicleType(rs.getString("vehicle_type"));
        return vehicle;
    }
}
