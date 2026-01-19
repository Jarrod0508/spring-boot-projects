package com.insurance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "claims")
public class ClaimEvent {
    @Id
    private String claimId;
    private String policyNumber;
    private String customerName;
    private String claimType;
    private Double amount;
    private String status;
    private String description;
    private LocalDateTime timestamp;
    private LocalDateTime lastUpdated;

}
