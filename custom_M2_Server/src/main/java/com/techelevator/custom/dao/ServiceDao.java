package com.techelevator.custom.dao;

import com.techelevator.custom.model.Service;

import java.util.List;

public interface ServiceDao {
    Service getServiceById (int serviceId);
    List<Service> allServicesOffered ();
    Service createService (Service service);
    Service updateService (int serviceId, Service service);
    Boolean deleteService (int serviceId);
}
