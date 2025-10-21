package com.example.vehicle_service_management.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;
    
    @Column(nullable = false)
    private String vehicleNumber;
    
    @Column(nullable = false)
    private String vehicleType;  // Car, Van, Truck, Bike
    
    @Column(nullable = false)
    private String ownerName;
    
    @Column(nullable = false)
    private String ownerContact;
    
    @Column(nullable = false)
    private LocalDate serviceDate;
    
    @Column(nullable = false)
    private Integer serviceYear;
    
    private String serviceDescription;
    
    private Double serviceCost;
    
    private String mechanicName;
    
    @Column(nullable = false)
    private String serviceStatus;  // Completed, Pending, In Progress
    
    // Default Constructor
    public Vehicle() {
    }
    
    // Parameterized Constructor
    public Vehicle(String vehicleNumber, String vehicleType, String ownerName, 
                   String ownerContact, LocalDate serviceDate, Integer serviceYear,
                   String serviceDescription, Double serviceCost, 
                   String mechanicName, String serviceStatus) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.ownerName = ownerName;
        this.ownerContact = ownerContact;
        this.serviceDate = serviceDate;
        this.serviceYear = serviceYear;
        this.serviceDescription = serviceDescription;
        this.serviceCost = serviceCost;
        this.mechanicName = mechanicName;
        this.serviceStatus = serviceStatus;
    }
    
    // Getters and Setters
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerContact() {
        return ownerContact;
    }

    public void setOwnerContact(String ownerContact) {
        this.ownerContact = ownerContact;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public Integer getServiceYear() {
        return serviceYear;
    }

    public void setServiceYear(Integer serviceYear) {
        this.serviceYear = serviceYear;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }

    public Double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(Double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public void setMechanicName(String mechanicName) {
        this.mechanicName = mechanicName;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "serviceId=" + serviceId +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", ownerContact='" + ownerContact + '\'' +
                ", serviceDate=" + serviceDate +
                ", serviceYear=" + serviceYear +
                ", serviceDescription='" + serviceDescription + '\'' +
                ", serviceCost=" + serviceCost +
                ", mechanicName='" + mechanicName + '\'' +
                ", serviceStatus='" + serviceStatus + '\'' +
                '}';
    }
}