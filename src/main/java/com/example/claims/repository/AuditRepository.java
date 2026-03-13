
package com.example.claims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.claims.model.AuditLog;

public interface AuditRepository extends JpaRepository<AuditLog, Long> {
}
