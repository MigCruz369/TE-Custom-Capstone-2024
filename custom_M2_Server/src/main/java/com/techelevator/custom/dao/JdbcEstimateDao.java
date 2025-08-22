package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.model.Estimate;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcEstimateDao implements EstimateDao{
    private final JdbcTemplate jdbcTemplate;

    public JdbcEstimateDao(DataSource dataSource) {
       jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Estimate getEstimateById(int givenEstimateID) {
        try {
            String sql = "SELECT * FROM estimate WHERE estimate_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, givenEstimateID);
            if (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                return estimate;
            }
            return null;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Estimate> getAllEstimates() {
        try {
            List<Estimate> allEstimates = new ArrayList<>();
            String sql = "SELECT * FROM estimate;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql);
            while (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                allEstimates.add(estimate);
            }
            return allEstimates;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Estimate> getEstimatesByVehicleId(int givenVehicleId) {
        try {
            List<Estimate> estimatesByVehicle = new ArrayList<>();
            String sql = "SELECT * FROM estimate WHERE vehicle_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, givenVehicleId);
            while (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                estimatesByVehicle.add(estimate);
            }
            return estimatesByVehicle;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Estimate> getEstimatesByUserId(int givenUserId) {
        try {
            List<Estimate> estimatesByUser = new ArrayList<>();
            String sql = "SELECT * FROM estimate WHERE user_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, givenUserId);
            while (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                estimatesByUser.add(estimate);
            }
            return estimatesByUser;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Estimate> getEstimatesByServiceDate(LocalDate givenServiceDate) {
        try {
            List<Estimate> estimatesByServiceDate = new ArrayList<>();
            String sql = "SELECT * FROM estimate WHERE service_date = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, givenServiceDate);
            while (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                estimatesByServiceDate.add(estimate);
            }
            return estimatesByServiceDate;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Estimate> getEstimatesWithinServiceDateRange(LocalDate fromServiceDate, LocalDate toServiceDate) {
        try {
            List<Estimate> estimatesInDateRange = new ArrayList<>();
            String sql = "SELECT * FROM estimate WHERE service_date BETWEEN ? AND ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, fromServiceDate, toServiceDate);
            while (rs.next()) {
                Estimate estimate = mapRowToEstimate(rs);
                estimatesInDateRange.add(estimate);
            }
            return estimatesInDateRange;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Estimate createEstimate(Estimate estimate) {
        try {
            String sql = "INSERT INTO estimate(user_id,vehicle_id,service_id,service_date,labor_cost) " +
                    "VALUES(?,?,?,?,?) RETURNING estimate_id;";
            int estimateId = jdbcTemplate.queryForObject(sql, int.class, estimate.getUserID(), estimate.getVehicleID(), estimate.getServiceID(), estimate.getServiceDate(), estimate.getLaborCost());
            return getEstimateById(estimateId);
        } catch (DataAccessException | NullPointerException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Estimate updateEstimate(int estimateId, Estimate estimate) {
        try {
            String sql = "UPDATE estimate SET user_id = ?,vehicle_id = ?,service_id = ?,service_date = ?,labor_cost = ? WHERE estimate_id = ?;";
            int rowsAffected = jdbcTemplate.update(sql, estimate.getUserID(), estimate.getVehicleID(), estimate.getServiceID(), estimate.getServiceDate(), estimate.getLaborCost(), estimateId);
            if (rowsAffected == 0) {
                throw new DaoException("No changes were made!");
            }
            return getEstimateById(estimateId);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Boolean deleteEstimate(int estimateId) {
        try {
            String sqlDelete = "DELETE FROM estimate WHERE estimate_id = ?;";
            int rowsAffected = jdbcTemplate.update(sqlDelete, estimateId);
            if (rowsAffected != 0) {
                return true;
            }
            return false;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    private static Estimate mapRowToEstimate (SqlRowSet rs) {
        Estimate estimate = new Estimate();
        estimate.setEstimateID(rs.getInt("estimate_id"));
        estimate.setUserID(rs.getInt("user_id"));
        estimate.setVehicleID(rs.getInt("vehicle_id"));
        estimate.setServiceID(rs.getInt("service_id"));
        if (rs.getDate("service_date").toLocalDate() != null) {
            estimate.setServiceDate(rs.getDate("service_date").toLocalDate());
        }
        estimate.setLaborCost(rs.getDouble("labor_cost"));
        return estimate;
    }
}

