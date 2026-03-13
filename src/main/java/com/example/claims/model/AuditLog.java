
package com.example.claims.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class AuditLog {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String action;
 private Long claimId;
 private Instant timestamp;

 public AuditLog() {}

 public AuditLog(String action, Long claimId) {
  this.action = action;
  this.claimId = claimId;
  this.timestamp = Instant.now();
 }
}
