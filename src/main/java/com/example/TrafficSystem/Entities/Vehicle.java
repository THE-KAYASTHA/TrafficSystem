package com.example.TrafficSystem.Entities;

import com.example.TrafficSystem.Enums.VehicleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {

    @Id
    @Column(length = 8, nullable = false,  unique = true)
    private String vehicleNumber;

    @Enumerated(value=EnumType.STRING)
    private VehicleType vehicleType;

    @ManyToOne
    @JoinColumn(name="owner_id")
    private Owner owner;


    @OneToMany(mappedBy = "vehicle")
    private List<Violation> violationList;

}
