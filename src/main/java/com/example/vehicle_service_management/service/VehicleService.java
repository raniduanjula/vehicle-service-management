package com.example.vehicle_service_management.service;

import java.util.List;

import com.example.vehicle_service_management.model.Vehicle;

public interface VehicleService {
    
    // Lab Sheet Question 1: Get all vehicles by service year
    List<Vehicle> getVehiclesByServiceYear(Integer year);
    
    // Lab Sheet Question 2: Get vehicle type by service ID
    String getVehicleTypeByServiceId(Long serviceId);
    
    // Lab Sheet Question 3: Delete all vehicles by service year
    int deleteVehiclesByServiceYear(Integer year);
    
    // Additional CRUD operations
    Vehicle saveVehicle(Vehicle vehicle);
    
    List<Vehicle> getAllVehicles();
    
    Vehicle getVehicleById(Long id);
    
    Vehicle updateVehicle(Long id, Vehicle vehicleDetails);
    
    void deleteVehicle(Long id);
}