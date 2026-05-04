package com.mca.spring.microservice.restclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mca.spring.microservice.model.Patient;

@FeignClient("API-GATEWAY-SERVICE")
public interface PatientRegistrationRestClient {
	
	@GetMapping("/PatientRegistrationService/api/patient/{id}")
	Patient getPatientDetails(@PathVariable int id);

}
