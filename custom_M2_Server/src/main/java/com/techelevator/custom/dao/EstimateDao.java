package com.techelevator.custom.dao;

import com.techelevator.custom.model.Estimate;

import java.time.LocalDate;
import java.util.List;

public interface EstimateDao {
        Estimate getEstimateById(int givenEstimateID);
        List<Estimate> getAllEstimates();
        List<Estimate> getEstimatesByVehicleId(int givenVehicleId);
        List<Estimate> getEstimatesByUserId(int givenUserId);
        List<Estimate> getEstimatesByServiceDate(LocalDate givenServiceDate);
        List<Estimate> getEstimatesWithinServiceDateRange(LocalDate fromServiceDate, LocalDate toServiceDate);
        Estimate createEstimate (Estimate estimate);
        Estimate updateEstimate (int estimateId, Estimate estimate);
        Boolean deleteEstimate (int estimateId);
}
