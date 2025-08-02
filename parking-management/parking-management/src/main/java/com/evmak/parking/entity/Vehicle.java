package com.evmak.parking.entity;

import jakarta.persistence.*; // For JPA annotations
import lombok.*; // For Lombok annotations

@Entity // ✅ Marks this class as a database entity
@Table(name = "vehicles") // ✅ Links this entity to the "vehicles" table
@Getter // ✅ Lombok will create all getters
@Setter // ✅ Lombok will create all setters
@NoArgsConstructor // ✅ Lombok creates a no-argument constructor
@AllArgsConstructor // ✅ Lombok creates a constructor with all fields
@Builder // ✅ Lombok adds a builder pattern
public class Vehicle {

    @Id // ✅ Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ Auto-increment
    private Long id;

    @ManyToOne // ✅ Many vehicles belong to one user
    @JoinColumn(name = "user_id", nullable = false) // ✅ Matches foreign key in DB
    private User user;

    @Column(name = "plate_number", nullable = false, unique = true)
    private String plateNumber;

    private String model;
    private String color;
}
