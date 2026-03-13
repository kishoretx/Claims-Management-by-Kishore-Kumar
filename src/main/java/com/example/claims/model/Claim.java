
package com.example.claims.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Claim {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String customerId;
 private String description;
 private Double amount;

 @Enumerated(EnumType.STRING)
 private ClaimStatus status;

 private boolean duplicateFlag;

 private Instant createdAt;
 private Instant updatedAt;

 @PrePersist
 public void prePersist() {
  createdAt = Instant.now();
  updatedAt = Instant.now();
  status = ClaimStatus.SUBMITTED;
 }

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
