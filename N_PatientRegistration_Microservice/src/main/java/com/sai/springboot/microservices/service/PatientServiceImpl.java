package com.sai.springboot.microservices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sai.springboot.microservices.entity.Patient;
import com.sai.springboot.microservices.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {

	@Autowired
	private PatientRepository patientRepository;

	
	@Override
	public Patient save(Patient Patient) {
		return patientRepository.save(Patient);
	}

	@Override
	public Patient update(Patient Patient) {
		return patientRepository.save(Patient);
	}

	@Override
	public void delete(Patient Patient) {
		patientRepository.delete(Patient);
	}

	@Override
	public Patient findById(int id) {
		return patientRepository.findById(id).get();
	}

	@Override
	public List<Patient> findAll() {
		return patientRepository.findAll();
	}

	
	/*
	 * @Override public List<Patient> findByUserId(int id) {
	 * 
	 * return PatientRepository.findByUserId(id); }
	 */
	

}
