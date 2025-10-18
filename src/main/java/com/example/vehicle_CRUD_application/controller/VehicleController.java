package com.example.vehicle_CRUD_application.controller;
import com.example.vehicle_CRUD_application.model.Vehicle;
import com.example.vehicle_CRUD_application.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }
    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id);
    }
    @PostMapping
    public Vehicle saveVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.saveVehicle(vehicle);
    }
    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
    }
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByServiceYear(@PathVariable int year) {
        return vehicleService.getVehiclesByServiceYear(year);
    }
    @GetMapping("/type/{serviceId}")
    public String getVehicleTypeByServiceId(@PathVariable Long serviceId) {
        return vehicleService.getVehicleTypeByServiceId(serviceId);
    }
    @DeleteMapping("/year/{year}")
    public void deleteVehiclesByServiceYear(@PathVariable int year) {
        vehicleService.deleteVehiclesByServiceYear(year);
    }
}