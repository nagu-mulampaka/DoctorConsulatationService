package com.mca.spring.microservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class DoctorNotFound extends RuntimeException{

	String message;
	public DoctorNotFound(String message) {
		super(message);
		this.message = message;
	}
}
