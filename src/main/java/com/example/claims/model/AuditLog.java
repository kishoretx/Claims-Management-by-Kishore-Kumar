package com.example.claims.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Entity for logging audit events related to claims.
 * Records actions performed on claims with timestamps.
 */
@Entity
public class AuditLog {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id; // Unique identifier for the audit log

 private String action; // The action performed (e.g., CLAIM_SUBMITTED)
 private Long claimId; // ID of the claim associated with the action
 private Instant timestamp; // Timestamp of the action

 /**
  * Default constructor.
  */
 public AuditLog() {}

 /**
  * Constructor for creating an audit log entry.
  * @param action the action performed
  * @param claimId the ID of the claim
  */
 public AuditLog(String action, Long claimId) {
  this.action = action;
  this.claimId = claimId;
  this.timestamp = Instant.now();
 }
}
