package com.mca.spring.microservice.dto;

import org.springframework.stereotype.Component;

import com.mca.spring.microservice.entity.Consultation;

@Component
public class ConsultationMapper {
	
	public ConsultationDto entityToDto(Consultation consultation) {
		ConsultationDto dto = new ConsultationDto();
        dto.setId(consultation.getId());
        dto.setDoctorname(consultation.getDoctorname());
        dto.setPatientid(consultation.getPatientid());
        dto.setObservations(consultation.getObservations());
        dto.setMedications(consultation.getMedications());
        return dto;
    }
    
    public Consultation dtoToEntity(ConsultationDto consulationDto) {
    	Consultation consultation = new Consultation();
    	consultation.setDoctorname(consulationDto.getDoctorname());
    	consultation.setPatientid(consulationDto.getPatientid());
    	consultation.setObservations(consulationDto.getObservations());
    	consultation.setMedications(consulationDto.getMedications());
        return consultation;
    }

}
