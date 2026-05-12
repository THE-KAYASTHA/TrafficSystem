package com.example.TrafficSystem.Entities;

import com.example.TrafficSystem.Enums.ViolationStatus;
import com.example.TrafficSystem.Enums.ViolationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Table(name ="Violation")

public class Violation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long violationId;


    @Enumerated(value = EnumType.STRING)
    private ViolationType violationType;


    private double fineAmount;

    @Enumerated(value=EnumType.STRING)
    private ViolationStatus violationStatus;


    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name ="vehicle_id")
    private Vehicle vehicle;
}
