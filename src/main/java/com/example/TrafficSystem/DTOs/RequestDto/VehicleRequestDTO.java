package com.example.TrafficSystem.DTOs.RequestDto;

import com.example.TrafficSystem.Enums.VehicleType;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Pattern;

@Getter
@Setter
public class VehicleRequestDTO {

    @Pattern(regexp = "^[A-Z0-9]{8}$", message = "Vehicle number must be 8 characters")
    private String vehicleNumber;

    private VehicleType vehicleType;
    private Long ownerId;
}
