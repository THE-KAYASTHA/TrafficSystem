package com.example.TrafficSystem.Repositories;

import com.example.TrafficSystem.Entities.Violation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViolationRepository extends JpaRepository<Violation,Long> {
}
