package com.evmak.parking.controller;

import com.evmak.parking.entity.ParkingSession;
import com.evmak.parking.repository.ParkingSessionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")
public class ParkingSessionController {

    private final ParkingSessionRepository sessionRepository;

    public ParkingSessionController(ParkingSessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    // CREATE
    @PostMapping
    public ParkingSession createSession(@RequestBody ParkingSession session) {
        return sessionRepository.save(session);
    }

    // READ ALL
    @GetMapping
    public List<ParkingSession> getAllSessions() {
        return sessionRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ParkingSession getSessionById(@PathVariable Long id) {
        return sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ParkingSession updateSession(@PathVariable Long id, @RequestBody ParkingSession updatedSession) {
        return sessionRepository.findById(id)
                .map(session -> {
                    session.setSpot(updatedSession.getSpot());
                    session.setVehicle(updatedSession.getVehicle());
                    session.setUser(updatedSession.getUser());
                    session.setStartTime(updatedSession.getStartTime());
                    session.setEndTime(updatedSession.getEndTime());
                    session.setStatus(updatedSession.getStatus());
                    session.setDurationMinutes(updatedSession.getDurationMinutes());
                    return sessionRepository.save(session);
                })
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteSession(@PathVariable Long id) {
        if (!sessionRepository.existsById(id)) {
            throw new RuntimeException("Session not found");
        }
        sessionRepository.deleteById(id);
        return "Session deleted successfully";
    }
}
