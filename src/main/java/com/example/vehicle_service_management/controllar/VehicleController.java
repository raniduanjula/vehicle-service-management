package com.example.vehicle_service_management.controllar;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicle_service_management.model.Vehicle;
import com.example.vehicle_service_management.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {
    
    @Autowired
    private VehicleService vehicleService;
    
    /**
     * ============================================================
     * LAB SHEET QUESTION 1
     * ============================================================
     * Endpoint to retrieve all vehicles serviced in a specific year
     * 
     * HTTP Method: GET
     * URL: /api/vehicles/year/{year}
     * Example: GET http://localhost:8080/api/vehicles/year/2023
     * 
     * @param year The service year to filter vehicles
     * @return List of vehicles serviced in the specified year
     */
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable Integer year) {
        try {
            List<Vehicle> vehicles = vehicleService.getVehiclesByServiceYear(year);
            
            if (vehicles.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * ============================================================
     * LAB SHEET QUESTION 2
     * ============================================================
     * Endpoint to retrieve only vehicle type by service ID
     * 
     * HTTP Method: GET
     * URL: /api/vehicles/{serviceId}/type
     * Example: GET http://localhost:8080/api/vehicles/1/type
     * 
     * @param serviceId The service ID to look up
     * @return JSON object containing serviceId and vehicleType
     */
    @GetMapping("/{serviceId}/type")
    public ResponseEntity<Map<String, String>> getVehicleType(@PathVariable Long serviceId) {
        try {
            String vehicleType = vehicleService.getVehicleTypeByServiceId(serviceId);
            
            Map<String, String> response = new HashMap<>();
            response.put("serviceId", serviceId.toString());
            response.put("vehicleType", vehicleType);
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * ============================================================
     * LAB SHEET QUESTION 3
     * ============================================================
     * Endpoint to delete all vehicle service records for a given year
     * 
     * HTTP Method: DELETE
     * URL: /api/vehicles/year/{year}
     * Example: DELETE http://localhost:8080/api/vehicles/year/2020
     * 
     * @param year The service year for which to delete all records
     * @return JSON object with deletion status and count
     */
    @DeleteMapping("/year/{year}")
    public ResponseEntity<Map<String, Object>> deleteVehiclesByYear(@PathVariable Integer year) {
        try {
            int deletedCount = vehicleService.deleteVehiclesByServiceYear(year);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Successfully deleted vehicle records");
            response.put("year", year);
            response.put("deletedCount", deletedCount);
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Failed to delete records");
            response.put("error", e.getMessage());
            
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // ============================================================
    // ADDITIONAL CRUD ENDPOINTS
    // ============================================================
    
    /**
     * Create a new vehicle service record
     * POST /api/vehicles
     */
    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        try {
            Vehicle savedVehicle = vehicleService.saveVehicle(vehicle);
            return new ResponseEntity<>(savedVehicle, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Get all vehicle service records
     * GET /api/vehicles
     */
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        try {
            List<Vehicle> vehicles = vehicleService.getAllVehicles();
            
            if (vehicles.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * Get vehicle service record by ID
     * GET /api/vehicles/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        try {
            Vehicle vehicle = vehicleService.getVehicleById(id);
            return new ResponseEntity<>(vehicle, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Update vehicle service record
     * PUT /api/vehicles/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, 
                                                  @RequestBody Vehicle vehicle) {
        try {
            Vehicle updatedVehicle = vehicleService.updateVehicle(id, vehicle);
            return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Delete a single vehicle service record
     * DELETE /api/vehicles/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteVehicle(@PathVariable Long id) {
        try {
            vehicleService.deleteVehicle(id);
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Vehicle record deleted successfully");
            response.put("deletedId", id.toString());
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}