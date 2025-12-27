package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Doctor;

public interface DoctorService {
    Doctor addDoctor(Doctor doctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long doctorId);
    Doctor updateDoctor(Long doctorId, Doctor newDetails);
    Doctor deleteDoctor(Long doctorId);
    Page<Doctor> getDoctorsPage(int offset,int size);
}
