package com.example.TrafficSystem.Services;

import com.example.TrafficSystem.DTOs.RequestDto.ViolationRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.ViolationResponseDTO;
import com.example.TrafficSystem.Entities.Vehicle;
import com.example.TrafficSystem.Entities.Violation;
import com.example.TrafficSystem.Enums.ViolationStatus;
import com.example.TrafficSystem.Repositories.VehicleRepository;
import com.example.TrafficSystem.Repositories.ViolationRepository;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ViolationService {

    @Autowired
    private ViolationRepository violationRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    // CREATE
    public ViolationResponseDTO createViolation(ViolationRequestDTO dto) {

        Vehicle vehicle = vehicleRepo.findById(dto.getVehicleNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        Violation violation = new Violation();

        violation.setViolationType(dto.getViolationType());
        violation.setFineAmount(dto.getFineAmount());
        violation.setViolationStatus(ViolationStatus.UNPAID);
        violation.setDateTime(LocalDateTime.now());
        violation.setVehicle(vehicle);

        Violation saved = violationRepo.save(violation);

        return mapToResponse(saved);
    }

    // GET BY ID
    public ViolationResponseDTO getViolationById(Long id) {

        Violation violation = violationRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Violation not found"));

        return mapToResponse(violation);
    }

    // GET ALL
    public List<ViolationResponseDTO> getAllViolations() {

        return violationRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE
    public ViolationResponseDTO updateViolation(Long id,
                                                ViolationRequestDTO dto) {

        Violation violation = violationRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Violation not found"));

        Vehicle vehicle = vehicleRepo.findById(dto.getVehicleNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        violation.setViolationType(dto.getViolationType());
        violation.setFineAmount(dto.getFineAmount());
        violation.setVehicle(vehicle);

        Violation updated = violationRepo.save(violation);

        return mapToResponse(updated);
    }

    // DELETE
    public String deleteViolation(Long id) {

        Violation violation = violationRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Violation not found"));

        violationRepo.delete(violation);

        return "Violation deleted successfully";
    }

    // DTO Mapper
    private ViolationResponseDTO mapToResponse(Violation violation) {

        ViolationResponseDTO dto = new ViolationResponseDTO();

        dto.setId(violation.getViolationId());
        dto.setViolationType(violation.getViolationType());
        dto.setFineAmount(violation.getFineAmount());
        dto.setStatus(violation.getViolationStatus());
        dto.setDateTime(violation.getDateTime());

        dto.setVehicleNumber(
                violation.getVehicle().getVehicleNumber()
        );

        return dto;
    }
}