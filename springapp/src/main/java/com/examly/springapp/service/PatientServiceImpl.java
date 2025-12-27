package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService{
    @Autowired
    private PatientRepository patientRepository;
    
    @Override
    public Patient addPatient(Patient patient) {
        if(patient == null) return null;
        return patientRepository.save(patient);

    }

    @Override
    public Patient deletePatient(Long patientId) {
         if(patientRepository.existsById(patientId)){
        Patient deleted=patientRepository.findById(patientId).orElse(null);
        patientRepository.deleteById(patientId);
        return deleted;
       }
       else{
        return null;
       }
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Patient getPatientById(Long patientId) {
        return patientRepository.findById(patientId).orElse(null);

    }

    @Override
    public Patient updatePatient(Long patientId, Patient newDetails) {
        if(!patientRepository.existsById(patientId)){
            return null;
        }
        Patient existing = patientRepository.findById(patientId).orElse(null);
        if(existing == null){
            return null;
        }
            existing.setName(newDetails.getName());
            existing.setEmail(newDetails.getEmail());
            existing.setPhone(newDetails.getPhone());
            existing.setAddress(newDetails.getAddress());
            existing.setAge(newDetails.getAge());
            return patientRepository.save(existing);
    }
}
    
