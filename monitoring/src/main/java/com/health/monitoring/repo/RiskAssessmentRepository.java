package com.health.monitoring.repo;

import com.health.monitoring.model.HealthRiskAssessment;
import com.health.monitoring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RiskAssessmentRepository extends JpaRepository<HealthRiskAssessment, Long> {
    Optional<HealthRiskAssessment> findByUser(User user);
}
