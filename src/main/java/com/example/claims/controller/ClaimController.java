package com.example.claims.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.claims.service.ClaimService;
import com.example.claims.model.*;

/**
 * REST Controller for handling claim-related operations.
 * Provides endpoints for submitting claims, retrieving claims by customer, updating status, and getting duplicates.
 */
@RestController
@RequestMapping("/claims")
public class ClaimController {

 private final ClaimService service;

 /** Constructor injecting the claim service. */
 public ClaimController(ClaimService service) {
  this.service = service;
 }

 /**
  * Submits a new claim.
  * @param claim the claim to submit
  * @return the saved claim
  */
 @PostMapping
 public Claim submitClaim(@RequestBody Claim claim) {
  return service.submitClaim(claim);
 }

 /**
  * Retrieves all claims.
  * @return list of claims
  */
 @GetMapping
 public List<Claim> getAllClaims() {
  return service.getAllClaims();
 }

 /**
  * Retrieves all claims for a specific customer.
  * @param customerId the customer ID
  * @return list of claims
  */
 @GetMapping("/customer/{customerId}")
 public List<Claim> getClaims(@PathVariable String customerId) {
  return service.getClaimsByCustomer(customerId);
 }

 /**
  * Updates the status of a claim.
  * @param id the claim ID
  * @param claim the claim object containing the new status
  * @return the updated claim
  */
 @PutMapping("/{id}/status")
 public Claim updateStatus(@PathVariable Long id, @RequestBody Claim claim) {
  return service.updateStatus(id, claim.getStatus());
 }

 /**
  * Retrieves all duplicate claims.
  * @return list of duplicate claims
  */
 @GetMapping("/duplicates")
 public List<Claim> duplicates() {
  return service.getDuplicateClaims();
 }
}
