package com.example.vehicle_service_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VehicleServiceManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(VehicleServiceManagementApplication.class, args);
		 System.out.println("\n========================================");
        System.out.println("Vehicle Service Management System Started!");
        System.out.println("========================================");
        System.out.println("Server running on: http://localhost:8080");
        System.out.println("API Base URL: http://localhost:8080/api/vehicles");
        System.out.println("\nLab Sheet 03 Endpoints:");
        System.out.println("1. GET /api/vehicles/year/{year} - Get vehicles by year");
        System.out.println("2. GET /api/vehicles/{id}/type - Get vehicle type by ID");
        System.out.println("3. DELETE /api/vehicles/year/{year} - Delete vehicles by year");
        System.out.println("========================================\n");
	}

}
