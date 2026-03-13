package com.example.claims.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Entity representing a claim in the system.
 * Contains details like customer ID, description, amount, status, and timestamps.
 */
@Entity
public class Claim {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id; // Unique identifier for the claim

 private String customerId; // ID of the customer who submitted the claim
 private String description; // Description of the claim
 private Double amount; // Claim amount

 @Enumerated(EnumType.STRING)
 private ClaimStatus status; // Current status of the claim

 private boolean duplicateFlag; // Flag indicating if the claim is a duplicate

 private Instant createdAt; // Timestamp when the claim was created
 private Instant updatedAt; // Timestamp when the claim was last updated

 /**
  * Sets default values before persisting the entity.
  */
 @PrePersist
 public void prePersist() {
  createdAt = Instant.now();
  updatedAt = Instant.now();
  status = ClaimStatus.SUBMITTED;
 }

 /**
  * Updates the updatedAt timestamp before updating the entity.
  */
 @PreUpdate
 public void preUpdate() {
  updatedAt = Instant.now();
 }

 public Long getId() { return id; }
 public String getCustomerId() { return customerId; }
 public void setCustomerId(String customerId) { this.customerId = customerId; }

 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }

 public Double getAmount() { return amount; }
 public void setAmount(Double amount) { this.amount = amount; }

 public ClaimStatus getStatus() { return status; }
 public void setStatus(ClaimStatus status) { this.status = status; }

 public boolean isDuplicateFlag() { return duplicateFlag; }
 public void setDuplicateFlag(boolean duplicateFlag) { this.duplicateFlag = duplicateFlag; }
}
