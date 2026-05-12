package com.example.TrafficSystem.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="Owner")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;
    private String name;
    private String licenseNumber;
    private String phoneNo;

    @OneToMany(mappedBy = "owner")
    private List<Vehicle> vehicleList;

    public void setPhone(String phone) {
        this.phoneNo=phone;
    }

    public String getPhone() {
    return phoneNo;

    }
}
