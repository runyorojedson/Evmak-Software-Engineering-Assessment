package com.evmak.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity // Marks this class as a JPA Entity (database table)
@Table(name = "parking_facilities") // Matches the DB table name
@Getter // Lombok generates getters
@Setter // Lombok generates setters
@NoArgsConstructor // Lombok generates no-args constructor
@AllArgsConstructor // Lombok generates all-args constructor
@Builder // Lombok adds builder pattern
public class ParkingFacility {
    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING) // Store enum as string in DB
    @Column(name = "facility_type")
    private FacilityType facilityType;

    private String address;

    @Column(name = "location_lat")
    private Double locationLat;

    @Column(name = "location_lng")
    private Double locationLng;

    @Column(name = "hourly_rate")
    private Double hourlyRate;

    @Column(name = "total_spots")
    private Integer totalSpots;
}
