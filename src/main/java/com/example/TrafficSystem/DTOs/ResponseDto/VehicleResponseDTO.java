package com.example.TrafficSystem.DTOs.ResponseDto;

import com.example.TrafficSystem.Enums.VehicleType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponseDTO {

    private String VehicleNumber;
    private VehicleType vehicleType;

    private Long ownerId;
    private String ownerName;
}
