package com.sai.springboot.microservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sai.springboot.microservices.entity.Patient;
import com.sai.springboot.microservices.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {

	@Autowired
	private PatientService patientService;
	

	@GetMapping("/")
	public List<Patient> findAllPatient() {

		return patientService.findAll();
	}

	@PostMapping("/")
	public Patient savePatient(@RequestBody Patient patient) {

		return patientService.save(patient);
	}

	@PutMapping("/{id}")
	public Patient updatePatient(@PathVariable("id") int id, @RequestBody Patient patient) {

		Patient dbPatient = patientService.findById(id);

		dbPatient.setPatientname(patient.getPatientname());
		dbPatient.setAddress(patient.getAddress());
		dbPatient.setContact(patient.getContact());
		dbPatient.setDetails(patient.getDetails());

		Patient updatedPatient = patientService.update(dbPatient);

		return updatedPatient;
	}

	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable("id") int id) {
		return patientService.findById(id);
	}

	@DeleteMapping("/{id}")
	public void deletePatient(@PathVariable("id") int id) {
		Patient entry = patientService.findById(id);
		patientService.delete(entry);
	}

	@PatchMapping("/{id}")
	public Patient partialupdatePatient(@PathVariable("id") int id, @RequestBody Patient patient) {

		String patientname = patient.getPatientname();
		String address = patient.getAddress();
		int contact = patient.getContact();
		String details = patient.getDetails();

		Patient dbPatient = patientService.findById(id);

		if (patientname != null && patientname.length() > 0)
			dbPatient.setPatientname(patientname);

		if (details != null && details.length() > 0)
			dbPatient.setDetails(details);

		if (address != null && address.length() > 0)
			dbPatient.setAddress(address);

		if (contact > 0)
			dbPatient.setContact(contact);

		Patient updatedPatient = patientService.update(dbPatient);

		return updatedPatient;
	}

}
