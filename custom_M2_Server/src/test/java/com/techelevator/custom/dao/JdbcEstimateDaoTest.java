package com.techelevator.custom.dao;

import com.techelevator.custom.model.Estimate;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

public class JdbcEstimateDaoTest extends BaseDaoTest {
    private final Estimate TESTIE_1 = new Estimate(1,1, 1, 1, LocalDate.of(2021,4,10), 100.00);
    private final Estimate TESTIE_2 = new Estimate(20,10, 1, 20, LocalDate.of(2022,10,10), 150.00);
    private final Estimate TESTIE_3 = new Estimate(9,7, 2, 9, LocalDate.of(2021,4,10), 100.00);
    private final Estimate TESTIE_4 = new Estimate(5,5, 2, 5, LocalDate.of(2021,8,12), 130.00);
    private final Estimate TESTIE_CRUD = new Estimate(98,8,15,4,LocalDate.of(2062,7,14),546.35);
    private JdbcEstimateDao estimateDao;
    @BeforeEach
    public void setUp() {
        estimateDao = new JdbcEstimateDao(dataSource);
    }
    @Test
    public void getEstimateById_HP() {
        Estimate estimate = estimateDao.getEstimateById(5);
        Assertions.assertEquals(TESTIE_4,estimate);

        estimate = estimateDao.getEstimateById(20);
        Assertions.assertEquals(TESTIE_2,estimate);
    }

    @Test
    public void getEstimateById_FailCase() {
        Estimate estimate = estimateDao.getEstimateById(214);
        Assertions.assertNull(estimate);
    }
    @Test
    public void getAllEstimates_HP() {
        List<Estimate> actualAllEstimates = estimateDao.getAllEstimates();

        Assertions.assertEquals(20,actualAllEstimates.size());
        Assertions.assertEquals(TESTIE_2,actualAllEstimates.getLast());
    }
    @Test
    public void getEstimatesByVehicleId_HP() {
        List<Estimate> actualEstimatesByVehicleId = estimateDao.getEstimatesByVehicleId(9);

        Assertions.assertEquals(1,actualEstimatesByVehicleId.size());
        Assertions.assertEquals(LocalDate.of(2021,4,10),actualEstimatesByVehicleId.get(0).getServiceDate());
    }

    @Test
    public void getEstimatesByVehicleId_FailCase() {
        List<Estimate> actualEstimatesByVehicleId = estimateDao.getEstimatesByVehicleId(65);
        Assertions.assertEquals(0,actualEstimatesByVehicleId.size());
    }
    @Test
    public void getEstimatesByUserId_HP() {
        List<Estimate> t3EstimatesByUserId = estimateDao.getEstimatesByUserId(7);
        Assertions.assertEquals(2,estimateDao.getEstimatesByUserId(7).size());

        List<Estimate> t4EstimatesByUserId = estimateDao.getEstimatesByUserId(5);
        Assertions.assertEquals(TESTIE_4.getLaborCost(),t4EstimatesByUserId.get(1).getLaborCost());

        List<Estimate> estimateForUserId4 = estimateDao.getEstimatesByUserId(4);
        Assertions.assertEquals(16,estimateForUserId4.getLast().getVehicleID());
    }

    @Test
    public void getEstimatesByUserId_FailCase() {
        List<Estimate> actualEstimatesByUserId = estimateDao.getEstimatesByUserId(41);
        Assertions.assertEquals(0,actualEstimatesByUserId.size());
    }
    @Test
    public void getEstimatesByServiceDate_HP() {
        List<Estimate> actualEstimatesByServiceDate = estimateDao.getEstimatesByServiceDate(LocalDate.of(2021,4,10));

        Assertions.assertEquals(2,actualEstimatesByServiceDate.size());
        Assertions.assertEquals(100,actualEstimatesByServiceDate.getFirst().getLaborCost());
    }

    @Test
    public void getEstimatesByServiceDate_FailCase() {
        List<Estimate> actualEstimatesByServiceDate = estimateDao.getEstimatesByServiceDate(LocalDate.of(2092,6,5));
        Assertions.assertEquals(0,actualEstimatesByServiceDate.size());
    }
    @Test
    public void getEstimatesWithinServiceDateRange_HP() {
        List<Estimate> t1EstimatesByServiceDateRange = estimateDao.getEstimatesWithinServiceDateRange(LocalDate.of(2023,3,18), LocalDate.of(2023,12,1));
        Assertions.assertEquals(5,t1EstimatesByServiceDateRange.size());
        List<Estimate> t2EstimatesByServiceDateRange = estimateDao.getEstimatesWithinServiceDateRange(LocalDate.of(2021,4,10), LocalDate.of(2021,12,12));
        Assertions.assertEquals(TESTIE_1,t2EstimatesByServiceDateRange.getFirst());
    }

    @Test
    public void getEstimatesWithinServiceDateRange_FailCase() {
        List<Estimate> actualEstimatesByServiceDateRange = estimateDao.getEstimatesWithinServiceDateRange(LocalDate.of(1652,6,5), LocalDate.of(1891,7,5));
        Assertions.assertEquals(0,actualEstimatesByServiceDateRange.size());
    }
    @Test
    public void createEstimate_HP() {
        Estimate estimate = estimateDao.createEstimate(TESTIE_CRUD);

        Assertions.assertEquals(TESTIE_CRUD.getServiceDate(),estimate.getServiceDate());
        Assertions.assertEquals(TESTIE_CRUD.getUserID(),estimate.getUserID());
    }
    @Test
    public void updateEstimate_HP() {
        Estimate estimate = estimateDao.updateEstimate(11,TESTIE_CRUD);

        Assertions.assertEquals(TESTIE_CRUD.getServiceID(),estimate.getServiceID());
        Assertions.assertEquals(546.35,estimate.getLaborCost());
    }
    @Test
    public void deleteEstimate_HP() {
        Assertions.assertTrue(estimateDao.deleteEstimate(9));
        Assertions.assertNull(estimateDao.getEstimateById(9));
    }
}
