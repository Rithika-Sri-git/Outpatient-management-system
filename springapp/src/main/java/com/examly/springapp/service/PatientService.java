package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Patient;

public interface PatientService {
    Patient addPatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(Long patientId);
    Patient updatePatient(Long patientId, Patient newDetails);
    Patient deletePatient(Long patientId);
}
