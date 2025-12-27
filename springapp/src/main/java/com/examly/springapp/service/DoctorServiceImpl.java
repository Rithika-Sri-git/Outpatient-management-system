package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor deleteDoctor(Long doctorId) {
       if(doctorRepository.existsById(doctorId)){
        Doctor deleted=doctorRepository.findById(doctorId).orElse(null);
        doctorRepository.deleteById(doctorId);
        return deleted;
       }
       else{
        return null;
       }
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(Long doctorId) {
        return doctorRepository.findById(doctorId).orElse(null);
    }

    @Override
    public Doctor updateDoctor(Long doctorId, Doctor newDetails) {
        if(!doctorRepository.existsById(doctorId)){
            return null;
        }
        Doctor existing = doctorRepository.findById(doctorId).orElse(null);
        if(existing == null){
            return null;
        }
            existing.setName(newDetails.getName());
            existing.setSpecialization(newDetails.getSpecialization());
            existing.setContactNumber(newDetails.getContactNumber());
            existing.setEmail(newDetails.getEmail());
            existing.setRoomNumber(newDetails.getRoomNumber());
            return doctorRepository.save(existing);
    }
    @Override
    public Page<Doctor> getDoctorsPage(int offset, int size){
        int pageNumber = offset / size;
        Pageable pageable = PageRequest.of(pageNumber, size, Sort.by("id").ascending()); 
        return doctorRepository.findAll(pageable); 
    }
}
