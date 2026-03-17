package com.example.claims.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.claims.repository.*;
import com.example.claims.model.*;

/**
 * Service class handling business logic for claims.
 * Includes submission, status updates, duplicate detection, and retrieval.
 */
@Service
public class ClaimService {

 private final ClaimRepository claimRepo;
 private final AuditRepository auditRepo;

 public ClaimService(ClaimRepository claimRepo, AuditRepository auditRepo) {
  this.claimRepo = claimRepo;
  this.auditRepo = auditRepo;
 }

 /**
  * Submits a new claim, saves it, logs the action, and checks for duplicates.
  * @param claim the claim to submit
  * @return the saved claim
  */
 public Claim submitClaim(Claim claim) {
  Claim saved = claimRepo.save(claim);
  auditRepo.save(new AuditLog("CLAIM_SUBMITTED", saved.getId()));
  detectDuplicate(saved);
  return saved;
 }

 /**
  * Retrieves all claims.
  * @return list of claims
  */
 public List<Claim> getAllClaims() {
  return claimRepo.findAll();
 }

 /**
  * Retrieves all claims for a given customer.
  * @param customerId the customer ID
  * @return list of claims
  */
 public List<Claim> getClaimsByCustomer(String customerId) {
  return claimRepo.findByCustomerId(customerId);
 }

 /**
  * Updates the status of a claim and logs the change.
  * @param id the claim ID
  * @param status the new status
  * @return the updated claim
  */
 public Claim updateStatus(Long id, ClaimStatus status) {
  Claim claim = claimRepo.findById(id).orElseThrow();
  claim.setStatus(status);
  Claim saved = claimRepo.save(claim);
  auditRepo.save(new AuditLog("STATUS_UPDATED_" + status, saved.getId()));
  return saved;
 }

 /**
  * Detects if the given claim is a duplicate based on customer, amount, and description.
  * @param claim the claim to check
  */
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

 /**
  * Retrieves all claims marked as duplicates.
  * @return list of duplicate claims
  */
 public List<Claim> getDuplicateClaims() {
  return claimRepo.findByDuplicateFlagTrue();
 }
}
