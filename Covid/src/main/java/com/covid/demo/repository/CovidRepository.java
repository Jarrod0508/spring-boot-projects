package com.covid.demo.repository;

import com.covid.demo.model.Covid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CovidRepository extends JpaRepository<Covid, Long> {
    List<Covid> findByDeletedFalse();
    Optional<Covid> findByIdAndDeletedFalse(Long id);
}
