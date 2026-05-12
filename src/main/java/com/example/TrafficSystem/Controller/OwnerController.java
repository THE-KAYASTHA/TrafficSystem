package com.example.TrafficSystem.Controller;

import com.example.TrafficSystem.DTOs.RequestDto.OwnerRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.OwnerResponseDTO;
import com.example.TrafficSystem.Services.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owner")
public class OwnerController {

    @Autowired
    private OwnerService service;

    // CREATE
    @PostMapping
    public OwnerResponseDTO createOwner(
            @RequestBody OwnerRequestDTO dto) {

        return service.createOwner(dto);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public OwnerResponseDTO getOwnerById(
            @PathVariable Long id) {

        return service.getOwnerById(id);
    }

    // GET ALL
    @GetMapping
    public List<OwnerResponseDTO> getAllOwners() {

        return service.getAllOwners();
    }

    // UPDATE
    @PutMapping("/{id}")
    public OwnerResponseDTO updateOwner(
            @PathVariable Long id,
            @RequestBody OwnerRequestDTO dto) {

        return service.updateOwner(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteOwner(
            @PathVariable Long id) {

        return service.deleteOwner(id);
    }


}
