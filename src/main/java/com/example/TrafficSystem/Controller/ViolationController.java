package com.example.TrafficSystem.Controller;

import com.example.TrafficSystem.DTOs.RequestDto.ViolationRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.ViolationResponseDTO;
import com.example.TrafficSystem.Services.ViolationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/violations")
public class ViolationController {

   @Autowired
   private ViolationService service;

    // CREATE
    @PostMapping
    public ViolationResponseDTO createViolation(
            @RequestBody ViolationRequestDTO dto) {

        return service.createViolation(dto);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ViolationResponseDTO getViolationById(
            @PathVariable Long id) {

        return service.getViolationById(id);
    }

    // GET ALL
    @GetMapping
    public List<ViolationResponseDTO> getAllViolations() {

        return service.getAllViolations();
    }

    // UPDATE
    @PutMapping("/{id}")
    public ViolationResponseDTO updateViolation(
            @PathVariable Long id,
            @RequestBody ViolationRequestDTO dto) {

        return service.updateViolation(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteViolation(
            @PathVariable Long id) {

        return service.deleteViolation(id);
    }
}