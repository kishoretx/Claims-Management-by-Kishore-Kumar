
package com.example.claims.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.claims.repository.*;
import com.example.claims.model.*;

@Service
public class ClaimService {

 private final ClaimRepository claimRepo;
 private final AuditRepository auditRepo;

 public ClaimService(ClaimRepository claimRepo, AuditRepository auditRepo) {
  this.claimRepo = claimRepo;
  this.auditRepo = auditRepo;
 }

 public Claim submitClaim(Claim claim) {
  Claim saved = claimRepo.save(claim);
  auditRepo.save(new AuditLog("CLAIM_SUBMITTED", saved.getId()));
  detectDuplicate(saved);
  return saved;
 }

 public List<Claim> getClaimsByCustomer(String customerId) {
  return claimRepo.findByCustomerId(customerId);
 }

 public Claim updateStatus(Long id, ClaimStatus status) {
  Claim claim = claimRepo.findById(id).orElseThrow();
  claim.setStatus(status);
  Claim saved = claimRepo.save(claim);
  auditRepo.save(new AuditLog("STATUS_UPDATED_" + status, saved.getId()));
  return saved;
 }

 private void detectDuplicate(Claim claim) {
  List<Claim> claims = claimRepo.findByCustomerId(claim.getCustomerId());
  for (Claim c : claims) {
   if (!c.getId().equals(claim.getId()) &&
       c.getAmount().equals(claim.getAmount()) &&
       c.getDescription().equalsIgnoreCase(claim.getDescription())) {
     claim.setDuplicateFlag(true);
     claimRepo.save(claim);
   }
  }
 }

 public List<Claim> getDuplicateClaims() {
  return claimRepo.findByDuplicateFlagTrue();
 }
}
