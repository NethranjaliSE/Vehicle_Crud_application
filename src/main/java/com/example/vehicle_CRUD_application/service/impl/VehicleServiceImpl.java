package com.example.vehicle_CRUD_application.service.impl;
import com.example.vehicle_CRUD_application.model.Vehicle;
import com.example.vehicle_CRUD_application.repository.VehicleRepository;
import com.example.vehicle_CRUD_application.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class VehicleServiceImpl implements VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;
    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    @Override
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id).orElse(null);
    }
    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        Vehicle existing = vehicleRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setVehicleType(vehicle.getVehicleType());
            existing.setOwnerName(vehicle.getOwnerName());
            existing.setServiceYear(vehicle.getServiceYear());
            existing.setServiceDescription(vehicle.getServiceDescription());
            return vehicleRepository.save(existing);
        }
        return null;
    }
    @Override
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }
    @Override
    public List<Vehicle> getVehiclesByServiceYear(int serviceYear) {
        return vehicleRepository.findByServiceYear(serviceYear);
    }
    @Override
    public String getVehicleTypeByServiceId(Long serviceId) {
        return vehicleRepository.findVehicleTypeByServiceId(serviceId);
    }
    @Override
    public void deleteVehiclesByServiceYear(int serviceYear) {
        vehicleRepository.deleteByServiceYear(serviceYear);
    }
}