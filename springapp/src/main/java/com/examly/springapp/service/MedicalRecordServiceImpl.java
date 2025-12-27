package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecord addMedicalRecord(MedicalRecord medicalRecord) {
        if (medicalRecord == null) return null;
        return medicalRecordRepository.save(medicalRecord);
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }

    @Override
    public MedicalRecord getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id).orElse(null);
    }

    @Override
    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord newRecord) {
        if (!medicalRecordRepository.existsById(id)) {
            return null;
        }
        MedicalRecord existing = medicalRecordRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setDiagnosis(newRecord.getDiagnosis());
        existing.setPrescription(newRecord.getPrescription());
        existing.setPatient(newRecord.getPatient());
        return medicalRecordRepository.save(existing);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatient(Long patientId) {
       return medicalRecordRepository.findByPatient_Id(patientId);
    }
}
