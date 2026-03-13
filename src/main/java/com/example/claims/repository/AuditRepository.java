package com.example.claims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.claims.model.AuditLog;

/**
 * Repository interface for AuditLog entities.
 * Extends JpaRepository for basic CRUD operations.
 */
public interface AuditRepository extends JpaRepository<AuditLog, Long> {
}
