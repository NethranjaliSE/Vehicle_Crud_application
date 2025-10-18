package com.example.vehicle_CRUD_application.service;
import com.example.vehicle_CRUD_application.model.Vehicle;
import java.util.List;
public interface VehicleService {
    List<Vehicle> getAllVehicles();
    Vehicle getVehicleById(Long id);
    Vehicle saveVehicle(Vehicle vehicle);
    Vehicle updateVehicle(Long id, Vehicle vehicle);
    void deleteVehicle(Long id);
    List<Vehicle> getVehiclesByServiceYear(int serviceYear);
    String getVehicleTypeByServiceId(Long serviceId);
    void deleteVehiclesByServiceYear(int serviceYear);
}