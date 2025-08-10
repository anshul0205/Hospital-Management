package com.app.service.intf;

import java.util.List;

import com.app.dto.PatientDTO;
import com.app.entity.modal.Patient;

public interface PatientServiceIntf {
	

	Patient savePatient(PatientDTO user); 

	String deletePatientById(Long patient_id);
	
	List<Patient> getAllPatients();

	Patient getPatientDetails(Long id);
	
	Patient updatePatientDetails(PatientDTO patient, long id);
	
	
}
