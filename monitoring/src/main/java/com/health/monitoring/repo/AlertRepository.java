package com.health.monitoring.repo;

import com.health.monitoring.model.HealthAlert;
import com.health.monitoring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<HealthAlert, Long> {
    List<HealthAlert> findByUser(User user);
}
