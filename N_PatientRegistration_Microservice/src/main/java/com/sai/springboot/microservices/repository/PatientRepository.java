package com.sai.springboot.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sai.springboot.microservices.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

	/*
	 * @Query(value = "SELECT * FROM patient where patientid = :id", nativeQuery =
	 * true) public List<Patient> findByUserId(Integer id);
	 */

}
