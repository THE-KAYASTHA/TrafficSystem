package com.example.TrafficSystem.DTOs.ResponseDto;

import com.example.TrafficSystem.Enums.ViolationStatus;
import com.example.TrafficSystem.Enums.ViolationType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
public class ViolationResponseDTO {

    private Long id;
    private ViolationType violationType;
    private double fineAmount;
    private ViolationStatus status;
    private LocalDateTime dateTime;

    private String vehicleNumber;
}