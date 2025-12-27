package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService{

    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Override
    public Appointment addAppointment(Appointment appointment) {
        if(appointment == null) return null;
        return appointmentRepository.save(appointment);

    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();

    }

    @Override
    public Appointment getAppointmentById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId).orElse(null);

    }

    @Override
    public Appointment updateAppointment(Long appointmentId, Appointment newDetails) {
        if(!appointmentRepository.existsById(appointmentId)){
            return null;
        }
        Appointment existing = appointmentRepository.findById(appointmentId).orElse(null);
        if(existing == null){
            return null;
        }
        existing.setPatient(newDetails.getPatient());
        existing.setDoctor(newDetails.getDoctor()); 
        existing.setAppointmentTime(newDetails.getAppointmentTime());
        existing.setStatus(newDetails.getStatus());
        existing.setNotes(newDetails.getNotes()); 
        return appointmentRepository.save(existing);
    }
    @Override 
    public Appointment deleteAppointment(Long appointmentId){
        if (appointmentRepository.existsById(appointmentId)){ 
            Appointment deleted = appointmentRepository.findById(appointmentId).orElse(null); 
            appointmentRepository.deleteById(appointmentId); 
            return deleted; 
        } 
        return null; 
    }
    @Override 
    public List<Appointment> getAppointmentsByStatus(String status) { 
        List<Appointment> list= appointmentRepository.findByStatus(status);
        return (list == null)? List.of() : list; 
    }
}
