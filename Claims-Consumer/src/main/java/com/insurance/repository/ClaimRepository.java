package com.insurance.repository;

import com.insurance.model.ClaimEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<ClaimEvent, String> {
}
