package com.sai.springboot.microservices.service;

import java.util.List;

import com.sai.springboot.microservices.entity.Patient;


public interface PatientService {
	
	public Patient save(Patient patient) ;

	public Patient update(Patient patient);

	public void delete(Patient patient);
	
	public Patient findById(int id);

	public List<Patient> findAll() ;
	
	/* public List<Patient> findByUserId(int id); */

}
