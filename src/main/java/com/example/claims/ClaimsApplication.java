package com.example.claims;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import com.example.claims.model.Claim;
import com.example.claims.model.ClaimStatus;
import com.example.claims.model.AuditLog;
import com.example.claims.repository.ClaimRepository;
import com.example.claims.repository.AuditRepository;
import com.example.claims.service.ClaimService;

/**
 * Main application class for the Claims Management System.
 * This Spring Boot application provides REST APIs for managing insurance claims,
 * including submission, status updates, and duplicate detection.
 */
@SpringBootApplication
public class ClaimsApplication {
 /**
  * Main method to start the Spring Boot application.
  * @param args command line arguments
  */
 public static void main(String[] args) {
  SpringApplication.run(ClaimsApplication.class, args);
 }

 /**
  * Bean to initialize sample data on application startup for testing purposes.
  * @param claimRepo repository for claims
  * @param auditRepo repository for audit logs
  * @param service claim service
  * @return CommandLineRunner
  */
 @Bean
 CommandLineRunner initData(ClaimRepository claimRepo, AuditRepository auditRepo, ClaimService service) {
  return args -> {
   // Create and submit sample claims for demonstration
   Claim c1 = new Claim();
   c1.setCustomerId("CUST100");
   c1.setDescription("Car accident");
   c1.setAmount(1200.0);
   service.submitClaim(c1); // Submit the claim and log audit

   Claim c2 = new Claim();
   c2.setCustomerId("CUST100");
   c2.setDescription("Home damage");
   c2.setAmount(9500.0);
   service.submitClaim(c2);
   service.updateStatus(c2.getId(), ClaimStatus.APPROVED); // Approve the claim

   Claim c3 = new Claim();
   c3.setCustomerId("CUST200");
   c3.setDescription("Theft");
   c3.setAmount(500.0);
   service.submitClaim(c3);
   service.updateStatus(c3.getId(), ClaimStatus.DENIED); // Deny the claim

   // Create a duplicate claim for testing duplicate detection
   Claim c4 = new Claim();
   c4.setCustomerId("CUST100");
   c4.setDescription("Car accident");
   c4.setAmount(1200.0);
   service.submitClaim(c4);
  };
 }
}
