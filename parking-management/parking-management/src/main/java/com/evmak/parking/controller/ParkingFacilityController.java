package com.evmak.parking.controller;

import com.evmak.parking.entity.ParkingFacility;
import com.evmak.parking.repository.ParkingFacilityRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/facilities")
public class ParkingFacilityController {

    private final ParkingFacilityRepository facilityRepository;

    public ParkingFacilityController(ParkingFacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    // CREATE
    @PostMapping
    public ParkingFacility createFacility(@RequestBody ParkingFacility facility) {
        return facilityRepository.save(facility);
    }

    // READ ALL
    @GetMapping
    public List<ParkingFacility> getAllFacilities() {
        return facilityRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ParkingFacility getFacilityById(@PathVariable Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ParkingFacility updateFacility(@PathVariable Long id, @RequestBody ParkingFacility updatedFacility) {
        return facilityRepository.findById(id)
                .map(facility -> {
                    facility.setName(updatedFacility.getName());
                    facility.setFacilityType(updatedFacility.getFacilityType());
                    facility.setAddress(updatedFacility.getAddress());
                    facility.setLocationLat(updatedFacility.getLocationLat());
                    facility.setLocationLng(updatedFacility.getLocationLng());
                    facility.setHourlyRate(updatedFacility.getHourlyRate());
                    facility.setTotalSpots(updatedFacility.getTotalSpots());
                    return facilityRepository.save(facility);
                })
                .orElseThrow(() -> new RuntimeException("Facility not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteFacility(@PathVariable Long id) {
        if (!facilityRepository.existsById(id)) {
            throw new RuntimeException("Facility not found");
        }
        facilityRepository.deleteById(id);
        return "Facility deleted successfully";
    }
}
