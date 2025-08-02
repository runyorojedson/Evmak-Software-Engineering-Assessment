package com.evmak.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_spots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Many spots belong to one facility
    @JoinColumn(name = "facility_id", nullable = false)
    private ParkingFacility facility;

    @Column(name = "spot_number", nullable = false)
    private String spotNumber;

    private String level;

    @Enumerated(EnumType.STRING)
    private SpotStatus status;
}
