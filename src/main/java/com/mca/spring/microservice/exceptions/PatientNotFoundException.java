package com.mca.spring.microservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class PatientNotFoundException extends RuntimeException{

	String message;
	public PatientNotFoundException(String message) {
		super(message);
		this.message = message;
	}
	
}
