package com.example.TrafficSystem.Services;

import com.example.TrafficSystem.DTOs.RequestDto.OwnerRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.OwnerResponseDTO;
import com.example.TrafficSystem.Entities.Owner;
import com.example.TrafficSystem.Repositories.OwnerRepository;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepository ownerRepo;

    public OwnerResponseDTO createOwner(OwnerRequestDTO dto){
        Owner owner = new Owner();
        owner.setName(dto.getName());
        owner.setLicenseNumber(dto.getLicenseNumber());
        owner.setPhone(dto.getPhone());

        Owner saved = ownerRepo.save(owner);

        return mapToResponse(saved);



    }

    public OwnerResponseDTO getOwnerById(Long id){
        Owner owner = ownerRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        return mapToResponse(owner);

    }


    public List<OwnerResponseDTO> getAllOwners(){

        return ownerRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public OwnerResponseDTO updateOwner(Long id, OwnerRequestDTO dto) {

        Owner owner = ownerRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        owner.setName(dto.getName());
        owner.setLicenseNumber(dto.getLicenseNumber());
        owner.setPhone(dto.getPhone());

        Owner updated = ownerRepo.save(owner);

        return mapToResponse(updated);
    }

    // DELETE
    public String deleteOwner(Long id) {

        Owner owner = ownerRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        ownerRepo.delete(owner);

        return "Owner deleted successfully";
    }
    // DTO Mapper
    private OwnerResponseDTO mapToResponse(Owner owner) {

        OwnerResponseDTO dto = new OwnerResponseDTO();

        dto.setId(owner.getOwnerId());
        dto.setName(owner.getName());
        dto.setLicenseNumber(owner.getLicenseNumber());
        dto.setPhone(owner.getPhone());

        return dto;
    }


}


