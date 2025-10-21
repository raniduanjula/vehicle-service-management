package com.example.vehicle_service_management.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.vehicle_service_management.model.Vehicle;
import com.example.vehicle_service_management.repository.VehicleRepository;
import com.example.vehicle_service_management.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    /**
     * LAB SHEET QUESTION 1
     * Get all vehicles serviced in a specific year
     */
    @Override
    public List<Vehicle> getVehiclesByServiceYear(Integer year) {
        return vehicleRepository.findByServiceYear(year);
    }
    
    /**
     * LAB SHEET QUESTION 2
     * Get only the vehicle type for a given service ID
     */
    @Override
    public String getVehicleTypeByServiceId(Long serviceId) {
        String vehicleType = vehicleRepository.findVehicleTypeByServiceId(serviceId);
        if (vehicleType == null) {
            throw new RuntimeException("Vehicle with service ID " + serviceId + " not found");
        }
        return vehicleType;
    }
    
    /**
     * LAB SHEET QUESTION 3
     * Delete all vehicle service records for a given year
     */
    @Override
    public int deleteVehiclesByServiceYear(Integer year) {
        return vehicleRepository.deleteByServiceYear(year);
    }
    
    // Additional CRUD operations implementation
    
    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    
    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    
    @Override
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
    }
    
    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
        Vehicle vehicle = getVehicleById(id);
        
        vehicle.setVehicleNumber(vehicleDetails.getVehicleNumber());
        vehicle.setVehicleType(vehicleDetails.getVehicleType());
        vehicle.setOwnerName(vehicleDetails.getOwnerName());
        vehicle.setOwnerContact(vehicleDetails.getOwnerContact());
        vehicle.setServiceDate(vehicleDetails.getServiceDate());
        vehicle.setServiceYear(vehicleDetails.getServiceYear());
        vehicle.setServiceDescription(vehicleDetails.getServiceDescription());
        vehicle.setServiceCost(vehicleDetails.getServiceCost());
        vehicle.setMechanicName(vehicleDetails.getMechanicName());
        vehicle.setServiceStatus(vehicleDetails.getServiceStatus());
        
        return vehicleRepository.save(vehicle);
    }
    
    @Override
    public void deleteVehicle(Long id) {
        Vehicle vehicle = getVehicleById(id);
        vehicleRepository.delete(vehicle);
    }
}