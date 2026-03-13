
package com.example.claims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.claims.model.Claim;
import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
 List<Claim> findByCustomerId(String customerId);
 List<Claim> findByDuplicateFlagTrue();
}
