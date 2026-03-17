package com.katha.auditSeverity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.katha.auditSeverity.model.AuditResponse;

public interface ExecutionStatusRepo extends JpaRepository<AuditResponse, Integer>{

}
