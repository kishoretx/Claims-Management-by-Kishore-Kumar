package com.example.claims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.claims.model.Claim;
import java.util.List;

/**
 * Repository interface for Claim entities.
 * Provides methods to find claims by customer and duplicates.
 */
public interface ClaimRepository extends JpaRepository<Claim, Long> {
 List<Claim> findByCustomerId(String customerId);
 List<Claim> findByDuplicateFlagTrue();
}
