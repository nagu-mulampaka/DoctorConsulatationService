package com.mca.spring.microservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mca.spring.microservice.entity.Consultation;

public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {

	public List<Consultation> findByPatientid(int patientid);

}
