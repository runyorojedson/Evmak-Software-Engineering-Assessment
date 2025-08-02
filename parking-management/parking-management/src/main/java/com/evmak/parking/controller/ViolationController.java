package com.evmak.parking.controller;

import com.evmak.parking.entity.Violation;
import com.evmak.parking.repository.ViolationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/violations")
public class ViolationController {

    private final ViolationRepository violationRepository;

    public ViolationController(ViolationRepository violationRepository) {
        this.violationRepository = violationRepository;
    }

    // CREATE
    @PostMapping
    public Violation createViolation(@RequestBody Violation violation) {
        return violationRepository.save(violation);
    }

    // READ ALL
    @GetMapping
    public List<Violation> getAllViolations() {
        return violationRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Violation getViolationById(@PathVariable Long id) {
        return violationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Violation not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Violation updateViolation(@PathVariable Long id, @RequestBody Violation updatedViolation) {
        return violationRepository.findById(id)
                .map(violation -> {
                    violation.setVehicle(updatedViolation.getVehicle());
                    violation.setFacility(updatedViolation.getFacility());
                    violation.setViolationType(updatedViolation.getViolationType());
                    violation.setFineAmount(updatedViolation.getFineAmount());
                    violation.setIssuedAt(updatedViolation.getIssuedAt());
                    violation.setStatus(updatedViolation.getStatus());
                    return violationRepository.save(violation);
                })
                .orElseThrow(() -> new RuntimeException("Violation not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteViolation(@PathVariable Long id) {
        if (!violationRepository.existsById(id)) {
            throw new RuntimeException("Violation not found");
        }
        violationRepository.deleteById(id);
        return "Violation deleted successfully";
    }
}
