package com.mca.spring.microservice.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mca.spring.microservice.dto.ConsultationDto;
import com.mca.spring.microservice.exceptions.PatientNotFoundException;
import com.mca.spring.microservice.model.Patient;
import com.mca.spring.microservice.restclient.PatientRegistrationRestClient;
import com.mca.spring.microservice.service.ConsultationService;

@RestController
@RequestMapping("/api/consultation")
public class ConsultationController {
	
	@Autowired
	private ConsultationService consultationService;
	
	@Autowired
	private PatientRegistrationRestClient patientRegistrationRestClient;
	
	@PostMapping("/")
	public ResponseEntity<?> createDoctor(@RequestBody ConsultationDto consultationDto) {
		
		// it needs to know patient details
		Patient patient = null;
		
		try {
			patient = patientRegistrationRestClient.getPatientDetails(consultationDto.getPatientid());
		} catch (Exception e) {
			throw new PatientNotFoundException("Patient not found with id: " + consultationDto.getPatientid());
		}
		
		System.out.println("Patient Details: " + patient);
		
		ConsultationDto savedDoctor = consultationService.createDoctor(consultationDto);
		Map<String, Object> response = new HashMap<>();
		response.put("message", "Doctor record saved successfully");
		response.put("Patient Details", patient);
		response.put("data", savedDoctor);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Map<String, Object>> getDoctorById(@PathVariable int id) {
		ConsultationDto doctor = consultationService.getDoctorById(id);
		Map<String, Object> response = new HashMap<>();
		response.put("message", "Doctor details retrieved successfully");
		response.put("data", doctor);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<ConsultationDto>> getAllDoctors() {
		return new ResponseEntity<>(consultationService.findAll(), HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Map<String, Object>> updateDoctor(
			             @PathVariable int id, 
			             @RequestBody ConsultationDto consultationDto) {
		ConsultationDto updatedDoctor = consultationService.updateDoctor(id, consultationDto);
		Map<String, Object> response = new HashMap<>();
		response.put("message", "Doctor updated successfully");
		response.put("data", updatedDoctor);
		return ResponseEntity.status(HttpStatus.OK).body(response);	
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Map<String, Object>> patchDoctor(
			              @PathVariable int id,
			              @RequestBody ConsultationDto consultationDto) {
		ConsultationDto patchDoctor = consultationService.patchDoctor(id, consultationDto);
		Map<String, Object> response = new HashMap<>();
		response.put("message", "Doctor partially updated");
		response.put("data", patchDoctor);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDoctor(@PathVariable int id) {
		consultationService.deleteDoctor(id);
		Map<String, String> response = new HashMap<>();
		response.put("message", "Doctor deleted successfully");
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/patientDetails/{patientid}")
	public ResponseEntity<?> getPatientDetailsById(@PathVariable int patientid) {
		List<ConsultationDto> patientDetails = consultationService.findByPatientid(patientid);
		if(!patientDetails.isEmpty()) {
			Map<String, Object> response = new HashMap<>();
			response.put("message", "Consultations found for the given patientId.");
			response.put("data", patientDetails);
			return ResponseEntity.ok(response);
		}
		else {
			Map<String, String> error = new HashMap<>();
			error.put("message", "No consultations found for patientId");
			error.put("id", String.valueOf(patientid));
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		}
		
	}

}
