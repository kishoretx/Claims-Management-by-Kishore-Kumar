package com.example.claims.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.claims.service.ClaimService;
import com.example.claims.model.*;

@RestController
@RequestMapping("/claims")
public class ClaimController {

 private final ClaimService service;

 public ClaimController(ClaimService service) {
  this.service = service;
 }

 @PostMapping
 public Claim submitClaim(@RequestBody Claim claim) {
  return service.submitClaim(claim);
 }

 @GetMapping("/customer/{customerId}")
 public List<Claim> getClaims(@PathVariable String customerId) {
  return service.getClaimsByCustomer(customerId);
 }

 @PutMapping("/{id}/status")
 public Claim updateStatus(@PathVariable Long id, @RequestBody Claim claim) {
  return service.updateStatus(id, claim.getStatus());
 }

 @GetMapping("/duplicates")
 public List<Claim> duplicates() {
  return service.getDuplicateClaims();
 }
}
