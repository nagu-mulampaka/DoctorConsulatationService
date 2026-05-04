package com.mca.spring.microservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mca.spring.microservice.dto.ConsultationDto;
import com.mca.spring.microservice.dto.ConsultationMapper;
import com.mca.spring.microservice.entity.Consultation;
import com.mca.spring.microservice.exceptions.DoctorNotFound;
import com.mca.spring.microservice.repository.ConsultationRepository;

@Service
public class ConsultationServiceImpl implements ConsultationService {
	
	@Autowired
	private ConsultationRepository consultationRepository;
	
	@Autowired
	private ConsultationMapper consultationMapper;

	@Override
	public ConsultationDto createDoctor(ConsultationDto consultationDto) {
		Consultation doctor = consultationMapper.dtoToEntity(consultationDto);
		Consultation createDoctor = consultationRepository.save(doctor);
		return consultationMapper.entityToDto(createDoctor);
	}

	@Override
	public ConsultationDto updateDoctor(int id, ConsultationDto consultationDto) {
		Consultation existingDoctor = consultationRepository.findById(id)
				.orElseThrow(()-> new DoctorNotFound(String.format("Doctor not found with id: %d", id)));
		
		existingDoctor.setDoctorname(consultationDto.getDoctorname());
		existingDoctor.setPatientid(consultationDto.getPatientid());
		existingDoctor.setObservations(consultationDto.getObservations());
		existingDoctor.setMedications(consultationDto.getMedications());
		return consultationMapper.entityToDto(existingDoctor);
	}

	@Override
	public ConsultationDto patchDoctor(int id, ConsultationDto consultationDto) {
		Consultation existingDoctor = consultationRepository.findById(id)
				.orElseThrow(()-> new DoctorNotFound(String.format("Doctor not found with id: %d", id)));
				
				String doctorName = consultationDto.getDoctorname();
				int patientId = consultationDto.getPatientid();
				String observations = consultationDto.getObservations();
				String medications = consultationDto.getMedications();
				
				if(doctorName != null && doctorName.length()>0) {
					existingDoctor.setDoctorname(doctorName);
				}
				
				if(patientId>0) {
					existingDoctor.setPatientid(patientId);
				}
				
				if(observations != null && observations.length()>0) {
					existingDoctor.setObservations(observations);
				}
				
				if(medications != null && medications.length()>0) {
					existingDoctor.setMedications(medications);
				}
				
				return consultationMapper.entityToDto(existingDoctor);
	}

	@Override
	public void deleteDoctor(int id) {
		Consultation doctor = consultationRepository.findById(id)
       		 .orElseThrow(()-> new DoctorNotFound(String.format("Doctor not found with id: %d", id)));
		consultationRepository.delete(doctor);
	}

	@Override
	public ConsultationDto getDoctorById(int id) {
		Consultation doctor = consultationRepository.findById(id)
				.orElseThrow(()-> new DoctorNotFound(String.format("Doctor not found with id: %d", id)));		
		return consultationMapper.entityToDto(doctor);
	}

	@Override
	public List<ConsultationDto> findAll() {
		List<Consultation> allDoctors = consultationRepository.findAll();
		return allDoctors.stream().map(consultationMapper::entityToDto).toList();
	}

	@Override
	public List<ConsultationDto> findByPatientid(int patientid) {
		List<Consultation> patientDetails = consultationRepository.findByPatientid(patientid);
        return patientDetails.stream()
        		.map(consultationMapper::entityToDto).toList();
	}

}
