package com.evmak.parking.controller;

import com.evmak.parking.entity.ParkingSpot;
import com.evmak.parking.repository.ParkingSpotRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spots")
public class ParkingSpotController {

    private final ParkingSpotRepository spotRepository;

    public ParkingSpotController(ParkingSpotRepository spotRepository) {
        this.spotRepository = spotRepository;
    }

    // CREATE
    @PostMapping
    public ParkingSpot createSpot(@RequestBody ParkingSpot spot) {
        return spotRepository.save(spot);
    }

    // READ ALL
    @GetMapping
    public List<ParkingSpot> getAllSpots() {
        return spotRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ParkingSpot getSpotById(@PathVariable Long id) {
        return spotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Spot not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ParkingSpot updateSpot(@PathVariable Long id, @RequestBody ParkingSpot updatedSpot) {
        return spotRepository.findById(id)
                .map(spot -> {
                    spot.setSpotNumber(updatedSpot.getSpotNumber());
                    spot.setLevel(updatedSpot.getLevel());
                    spot.setStatus(updatedSpot.getStatus());
                    spot.setFacility(updatedSpot.getFacility());
                    return spotRepository.save(spot);
                })
                .orElseThrow(() -> new RuntimeException("Spot not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteSpot(@PathVariable Long id) {
        if (!spotRepository.existsById(id)) {
            throw new RuntimeException("Spot not found");
        }
        spotRepository.deleteById(id);
        return "Spot deleted successfully";
    }
}
