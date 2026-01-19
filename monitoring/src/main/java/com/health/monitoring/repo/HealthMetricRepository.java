package com.health.monitoring.repo;

import com.health.monitoring.model.HealthMetric;
import com.health.monitoring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface HealthMetricRepository extends JpaRepository<HealthMetric,Long> {
    List<HealthMetric> findByUser(User user);

    List<HealthMetric> findByUserAndType(User user, String type);

    List<HealthMetric> findByUserAndRecordedAtAfter(
            User user,
            LocalDateTime after
    );
}
