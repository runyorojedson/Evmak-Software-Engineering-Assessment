package com.evmak.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pricing_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PricingRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "facility_id", nullable = false)
    private ParkingFacility facility;

    @Enumerated(EnumType.STRING)
    private PricingRuleType ruleType;

    @Column(name = "condition_text")
    private String conditionText;

    private Double multiplier;

    private Boolean active;
}
