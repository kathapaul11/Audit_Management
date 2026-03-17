package com.katha.auditSeverity.service;

import com.katha.auditSeverity.exception.InvalidChoiceException;
import com.katha.auditSeverity.model.AuditRequest;
import com.katha.auditSeverity.model.AuditResponse;

public interface ExecutionService {

	public AuditResponse projectExecutionStatus(String token,AuditRequest auditRequest) throws InvalidChoiceException;
	
}
