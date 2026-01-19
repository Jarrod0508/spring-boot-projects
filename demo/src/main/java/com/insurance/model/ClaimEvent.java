package com.insurance.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class ClaimEvent {
    private String claimId;
    private String policyNumber;
    private String customerName;
    private String claimType;
    private Double amount;
    private String status;
    private String description;
    private LocalDateTime timestamp;
}
