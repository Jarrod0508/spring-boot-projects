package com.insurance.controller;

import com.insurance.model.ClaimEvent;
import com.insurance.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping("/submit")
    public String submitClaim(@RequestBody ClaimEvent claim) {
        claimService.submitClaim(claim);
        return "Claim submitted.";
    }

    @PostMapping("/{id}/approve")
    public String approve(@PathVariable String id, @RequestBody ClaimEvent claim) {
        claimService.approveClaim(id, claim);
        return "Claim approved.";
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable String id, @RequestBody ClaimEvent claim) {
        claimService.rejectClaim(id, claim);
        return "Claim rejected.";
    }

    @PostMapping("/{id}/pay")
    public String pay(@PathVariable String id, @RequestBody ClaimEvent claim) {
        claimService.payClaim(id, claim);
        return "Claim paid.";
    }
}
