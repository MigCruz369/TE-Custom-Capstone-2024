package com.techelevator.custom.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Arrays;
import java.util.Objects;

public class Service {
    @NotNull
    @Min(value = 1, message = "Service ID should be greater than 0!")
    private int serviceID;
    @NotEmpty(message = "Please provide a valid service.")
    private String serviceType;
    @NotNull
    @Min(value = 25, message = "Please provide a service rate at or above $25 per hour.")
    private double serviceRateHourly;
    @NotNull
    @NotEmpty(message = "Please explain service accomplishments.")
    private String[] serviceComponents;
    @NotNull
    @NotEmpty(message = "Please describe this service.")
    private String serviceDescription;
    @NotNull
    @NotEmpty(message = "Enter price statement hook without price value.")
    private String servicePriceStatement;


    public Service(){

    }

    public Service(int serviceID, String serviceType, double serviceRateHourly, String[] serviceComponents, String serviceDescription, String servicePriceStatement) {
        this.serviceID = serviceID;
        this.serviceType = serviceType;
        this.serviceRateHourly = serviceRateHourly;
        this.serviceComponents = serviceComponents;
        this.serviceDescription = serviceDescription;
        this.servicePriceStatement = servicePriceStatement;
    }

    @Override
    public String toString() {
        return "Service{" +
                "serviceID=" + serviceID +
                ", serviceType='" + serviceType + '\'' +
                ", serviceRateHourly=" + serviceRateHourly +
                ", serviceComponents=" + Arrays.toString(serviceComponents) +
                ", serviceDescription='" + serviceDescription + '\'' +
                ", servicePriceStatement='" + servicePriceStatement + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Service service = (Service) o;
        return serviceID == service.serviceID && Double.compare(serviceRateHourly, service.serviceRateHourly) == 0 && Objects.equals(serviceType, service.serviceType) && Arrays.equals(serviceComponents, service.serviceComponents) && Objects.equals(serviceDescription, service.serviceDescription) && Objects.equals(servicePriceStatement, service.servicePriceStatement);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(serviceID, serviceType, serviceRateHourly, serviceDescription, servicePriceStatement);
        result = 31 * result + Arrays.hashCode(serviceComponents);
        return result;
    }

    public String[] getServiceComponents() {
        return serviceComponents;
    }

    public void setServiceComponents(String[] serviceComponents) {
        this.serviceComponents = serviceComponents;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }

    public String getServicePriceStatement() {
        return servicePriceStatement;
    }

    public void setServicePriceStatement(String servicePriceStatement) {
        this.servicePriceStatement = servicePriceStatement;
    }

    public int getServiceID() {
        return serviceID;
    }

    public void setServiceID(int serviceID) {
        this.serviceID = serviceID;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public double getServiceRateHourly() {
        return serviceRateHourly;
    }

    public void setServiceRateHourly(double serviceRateHourly) {
        this.serviceRateHourly = serviceRateHourly;
    }
}
