package com.insurance.controller;

import com.insurance.model.ClaimEvent;
import com.insurance.repository.ClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private ClaimRepository claimRepository;

    @GetMapping
    public List<ClaimEvent> getAllClaims() {
        return claimRepository.findAll();
    }

    @GetMapping("/{id}")
    public ClaimEvent getClaimById(@PathVariable String id) {
        return claimRepository.findById(id).orElse(null);
    }
}
