package com.healthinsurance.claims.repository;

import com.healthinsurance.claims.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}
