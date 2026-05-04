package com.mca.spring.microservice.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PatientNotFoundException.class)
	public ResponseEntity<?> handlePatientNotFountException(PatientNotFoundException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("error", ex.getMessage());
		error.put("status", HttpStatus.NOT_FOUND);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	} 
	
	@ExceptionHandler(DoctorNotFound.class)
	public ResponseEntity<?> handleDoctorNotFountException(DoctorNotFound ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("error", ex.getMessage());
		error.put("status", HttpStatus.NOT_FOUND);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

}
