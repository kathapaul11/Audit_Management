package com.katha.auditchecklist.services;

import java.util.List;

import com.katha.auditchecklist.exception.InvalidChoiceException;



public interface AuditChecklistService{
	
	
	public List<String> getChecklistQuestions(String auditType)throws InvalidChoiceException;

}
