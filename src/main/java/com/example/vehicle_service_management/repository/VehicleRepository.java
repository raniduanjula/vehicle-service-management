package com.example.vehicle_service_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.vehicle_service_management.model.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    /**
     * QUESTION 1: Retrieve all vehicles serviced in a specific year
     * Method to find all vehicle service records for a given service year
     * 
     * @param serviceYear The year for which to retrieve service records
     * @return List of vehicles serviced in the specified year
     */
    List<Vehicle> findByServiceYear(Integer serviceYear);
    
    /**
     * QUESTION 2: Retrieve only the vehicle type for a given service ID
     * This method returns just the vehicle type without fetching full entity
     * Using @Query annotation for custom JPQL query
     * 
     * @param serviceId The service ID to look up
     * @return The vehicle type (Car, Van, Truck, Bike)
     */
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);
    
    /**
     * QUESTION 3: Delete all vehicle service records for a given year
     * This method removes all service records from a specific year
     * @Modifying indicates this query modifies data in the database
     * @Transactional ensures database consistency during the operation
     * 
     * @param serviceYear The year for which to delete all service records
     * @return Number of records deleted
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :serviceYear")
    int deleteByServiceYear(@Param("serviceYear") Integer serviceYear);
}