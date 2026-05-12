package com.example.TrafficSystem.DTOs.RequestDto;

import com.example.TrafficSystem.Enums.ViolationType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ViolationRequestDTO {
    private ViolationType violationType;
    private double fineAmount;
    private String vehicleNumber;


}
