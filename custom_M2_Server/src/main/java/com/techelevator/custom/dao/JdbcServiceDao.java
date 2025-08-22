package com.techelevator.custom.dao;

import com.techelevator.custom.exception.DaoException;
import com.techelevator.custom.model.Service;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;
@Component
public class JdbcServiceDao implements ServiceDao{
    private final JdbcTemplate jdbcTemplate;

    public JdbcServiceDao(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Service getServiceById(int serviceId) {
        try {
            String sql = "SELECT * FROM service WHERE service_id = ?;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql, serviceId);
            if (rs.next()) {
                Service service = mapRowToService(rs);
                return service;
            }
            return null;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Service> allServicesOffered() {
        try {
            List<Service> allServices = new ArrayList<>();
            String sql = "SELECT * FROM service;";
            SqlRowSet rs = jdbcTemplate.queryForRowSet(sql);
            while (rs.next()) {
                Service service = mapRowToService(rs);
                allServices.add(service);
            }
            return allServices;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Service createService(Service service) {
        try {
            String sql = "INSERT INTO service (service_type,service_rate_hourly,service_components,service_description,service_price_statement) " +
                    "VALUES(?,?,?,?,?) RETURNING service_id;";
            int serviceId = jdbcTemplate.queryForObject(sql, int.class, service.getServiceType(), service.getServiceRateHourly(),service.getServiceComponents(),service.getServiceDescription(),service.getServicePriceStatement());
            return getServiceById(serviceId);
        } catch (DataAccessException | NullPointerException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Service updateService(int serviceId, Service service) {
        try {
            String sql = "UPDATE service SET service_type = ?,service_rate_hourly = ?,service_components = ?,service_description = ?,service_price_statement = ? WHERE service_id = ?;";
            int rowsAffected = jdbcTemplate.update(sql,service.getServiceType(), service.getServiceRateHourly(),service.getServiceComponents(),service.getServiceDescription(),service.getServicePriceStatement(),serviceId);
            if (rowsAffected == 0) {
                throw new DaoException("No changes were made!");
            }
            return getServiceById(serviceId);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public Boolean deleteService(int serviceId) {
        try {
            String sqlFk1 = "DELETE FROM estimate WHERE service_id = ?;";
            jdbcTemplate.update(sqlFk1, serviceId);
            String sqlDelete = "DELETE FROM service WHERE service_id = ?;";
            int rowsAffected = jdbcTemplate.update(sqlDelete, serviceId);
            if (rowsAffected != 0) {
                return true;
            }
            return false;
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    private static Service mapRowToService(SqlRowSet rs) {
        Service service = new Service();
        service.setServiceID(rs.getInt("service_id"));
        service.setServiceType(rs.getString("service_type"));
        service.setServiceRateHourly(rs.getDouble("service_rate_hourly"));
        service.setServiceComponents(rs.getString("service_components").split("\\."));
        service.setServiceDescription(rs.getString("service_description"));
        service.setServicePriceStatement(rs.getString("service_price_statement"));
        return service;
    }
}
