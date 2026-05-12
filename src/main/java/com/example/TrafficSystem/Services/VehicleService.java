package com.example.TrafficSystem.Services;


import com.example.TrafficSystem.DTOs.RequestDto.VehicleRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.VehicleResponseDTO;
import com.example.TrafficSystem.Entities.Owner;
import com.example.TrafficSystem.Entities.Vehicle;
import com.example.TrafficSystem.Repositories.OwnerRepository;
import com.example.TrafficSystem.Repositories.VehicleRepository;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {


    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private OwnerRepository ownerRepo;
    public VehicleResponseDTO createVehicle(VehicleRequestDTO dto) {

        Owner owner = ownerRepo.findById(dto.getOwnerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));
        Vehicle vehicle =new Vehicle();
        vehicle.setVehicleNumber(dto.getVehicleNumber());
        vehicle.setVehicleType(dto.getVehicleType());
        vehicle.setOwner(owner);

        Vehicle saved = vehicleRepo.save(vehicle);

        return mapToResponse(vehicle);

    }

    public VehicleResponseDTO getVehicleById(String vehicleNumber) {
        Vehicle vehicle = vehicleRepo.findById(vehicleNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        return mapToResponse(vehicle);
    }

    public List<VehicleResponseDTO> getAllVehicles() {

        return vehicleRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public VehicleResponseDTO updateVehicle(String vehicleNumber, VehicleRequestDTO dto) {

        Vehicle vehicle = vehicleRepo.findById(vehicleNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        Owner owner = ownerRepo.findById(dto.getOwnerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        vehicle.setVehicleType(dto.getVehicleType());
        vehicle.setOwner(owner);

        Vehicle updated = vehicleRepo.save(vehicle);

        return mapToResponse(updated);
    }

    public String deleteVehicle(String vehicleNumber) {
        Vehicle vehicle = vehicleRepo.findById(vehicleNumber)
                          .orElseThrow(() ->
                          new ResourceNotFoundException("Vehicle not found"));

        vehicleRepo.delete(vehicle);
        return "Vehicle deleted successfully";
    }

    private VehicleResponseDTO mapToResponse(Vehicle vehicle){

        VehicleResponseDTO vehicleResponse = new VehicleResponseDTO();
        vehicleResponse.setVehicleNumber(vehicle.getVehicleNumber());
        vehicleResponse.setVehicleType(vehicle.getVehicleType());
        vehicleResponse.setOwnerId(vehicle.getOwner().getOwnerId());
        vehicleResponse.setOwnerName(vehicle.getOwner().getName());

        return vehicleResponse;

    }
}
