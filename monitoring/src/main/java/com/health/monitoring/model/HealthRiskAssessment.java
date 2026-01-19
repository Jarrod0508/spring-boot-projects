package com.health.monitoring.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "health_risk_assessments",
        uniqueConstraints = @UniqueConstraint(columnNames = "user_id")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthRiskAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private Double bmi;

    @Column(nullable = false)
    private String cardioRiskLevel;

    @Column(nullable = false)
    private String diabetesRiskLevel;

    @Column(nullable = false)
    private LocalDateTime assessedAt;

    @PrePersist
    public void prePersist() {
        this.assessedAt = LocalDateTime.now();
    }
}
