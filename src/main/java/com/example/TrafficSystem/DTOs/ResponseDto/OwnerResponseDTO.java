package com.example.TrafficSystem.DTOs.ResponseDto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OwnerResponseDTO {

    private Long id;
    private String name;
    private String licenseNumber;
    private String phone;
}
