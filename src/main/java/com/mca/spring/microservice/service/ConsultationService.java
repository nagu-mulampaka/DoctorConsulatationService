package com.mca.spring.microservice.service;

import java.util.List;

import com.mca.spring.microservice.dto.ConsultationDto;

public interface ConsultationService {
	
	public ConsultationDto createDoctor(ConsultationDto consultationDto);
	public ConsultationDto updateDoctor(int id, ConsultationDto consultationDto);
	public ConsultationDto patchDoctor(int id, ConsultationDto consultationDto);
	public void deleteDoctor(int id);
	public ConsultationDto getDoctorById(int id);
	public List<ConsultationDto> findAll();
	public List<ConsultationDto> findByPatientid(int patientid);

}
