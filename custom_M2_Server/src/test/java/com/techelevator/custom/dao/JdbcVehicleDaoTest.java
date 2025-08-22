package com.techelevator.custom.dao;

import com.techelevator.custom.model.Vehicle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class JdbcVehicleDaoTest extends BaseDaoTest {
    private final Vehicle TESTIE_CRUD = new Vehicle(100,1,"Scooter");
    private final Vehicle TESTIE_1 = new Vehicle(14,1,"Truck");
    private final Vehicle TESTIE_2 = new Vehicle(10,8,"SUV");
    private final Vehicle TESTIE_3 = new Vehicle(13,11,"SUV");
    private final Vehicle TESTIE_4 = new Vehicle(1,1,"SUV");
    private JdbcVehicleDao vehicleDao;
    @BeforeEach
    public void setUp() {
        vehicleDao = new JdbcVehicleDao(dataSource);
    }
    @Test
    public void getVehicleById_HP(){
        Vehicle vehicle = vehicleDao.getVehicleById(10);
        Assertions.assertEquals(TESTIE_2,vehicle);

        vehicle = vehicleDao.getVehicleById(14);
        Assertions.assertEquals(TESTIE_1,vehicle);
    }

    @Test
    public void getVehicleById_FailCase(){
        Vehicle vehicle = vehicleDao.getVehicleById(321);
        Assertions.assertNull(vehicle);
    }

    @Test
    public void getAllVehicles_HP(){
        List<Vehicle> actualAllVehicles = vehicleDao.getAllVehicles();

        Assertions.assertEquals(20,actualAllVehicles.size());
        Assertions.assertEquals(TESTIE_4,actualAllVehicles.getFirst());
        Assertions.assertEquals(TESTIE_3,actualAllVehicles.get(12));
    }

    @Test
    public void getVehiclesByClientId_HP(){
        List<Vehicle> actualAllVehiclesByClientId = vehicleDao.getVehiclesByUserId(8);

        Assertions.assertEquals(2,actualAllVehiclesByClientId.size());
        Assertions.assertEquals("SUV",actualAllVehiclesByClientId.getFirst().getVehicleType());
        Assertions.assertEquals(19,actualAllVehiclesByClientId.getLast().getVehicleID());
    }

    @Test
    public void getVehiclesByClientId_FailCase(){
        List<Vehicle> actualAllVehiclesByClientId = vehicleDao.getVehiclesByUserId(254);

        Assertions.assertEquals(0,actualAllVehiclesByClientId.size());
    }

    @Test
    public void getVehiclesByType_HP(){
        List<Vehicle> actualAllVehiclesByType = vehicleDao.getVehiclesByType("SUV");

        Assertions.assertEquals(7,actualAllVehiclesByType.size());
        Assertions.assertEquals(TESTIE_3,actualAllVehiclesByType.get(4));
        Assertions.assertEquals(TESTIE_4,actualAllVehiclesByType.getFirst());
    }

    @Test
    public void getVehiclesByType_FailCase(){
        List<Vehicle> actualAllVehiclesByType = vehicleDao.getVehiclesByType("Motorcycle");

        Assertions.assertEquals(0,actualAllVehiclesByType.size());
    }
    @Test
    public void createVehicle(){
        Vehicle vehicle = vehicleDao.createVehicle(TESTIE_CRUD);

        Assertions.assertEquals(TESTIE_CRUD.getVehicleType(),vehicle.getVehicleType());
        Assertions.assertEquals(TESTIE_CRUD.getUserID(),vehicle.getUserID());
    }

    @Test
    public void updateVehicle(){
        Vehicle vehicle = vehicleDao.updateVehicle(1,TESTIE_CRUD);

        Assertions.assertEquals(TESTIE_CRUD.getVehicleType(),vehicle.getVehicleType());
        Assertions.assertEquals(TESTIE_CRUD.getUserID(),vehicle.getUserID());
    }

    @Test
    public void deleteVehicle(){
        Assertions.assertTrue(vehicleDao.deleteVehicle(15));
        Assertions.assertNull(vehicleDao.getVehicleById(15));
    }


}
