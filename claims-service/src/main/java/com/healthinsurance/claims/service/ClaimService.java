package com.healthinsurance.claims.service;

import com.healthinsurance.claims.model.Claim;
import com.healthinsurance.claims.repository.ClaimRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClaimService {

    private final ClaimRepository repository;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    public List<Claim> findAll() {
        return repository.findAll();
    }

    public Claim findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Claim not found with id: " + id));
    }

    public Claim save(Claim claim) {
        if (claim.getClaimStatus() == null || claim.getClaimStatus().isBlank()) {
            claim.setClaimStatus("SUBMITTED");
        }
        if (claim.getClaimDate() == null) {
            claim.setClaimDate(LocalDate.now());
        }
        return repository.save(claim);
    }
}
