package com.evmak.parking.repository;

import com.evmak.parking.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this interface as a Spring Bean for data access
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
