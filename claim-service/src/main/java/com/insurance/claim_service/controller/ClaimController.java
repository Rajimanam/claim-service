package com.insurance.claim_service.controller;


import com.insurance.claim_service.model.Claim;
import com.insurance.claim_service.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    @Autowired
    private ClaimRepository claimRepository;

    // Create a new claim
    @PostMapping
    public Claim createClaim(@RequestBody Claim claim) {
        return claimRepository.save(claim);
    }

    // Get all claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    // Get one claim by ID
    @GetMapping("/{id}")
    public Claim getClaimById(@PathVariable Long id) {
        return claimRepository.findById(id).orElse(null);
    }

    // Delete a claim
    @DeleteMapping("/{id}")
    public String deleteClaim(@PathVariable Long id) {
        claimRepository.deleteById(id);
        return "Claim deleted with id: " + id;
    }
}

