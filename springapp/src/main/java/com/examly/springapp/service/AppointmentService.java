package com.examly.springapp.service;
import java.util.List;

import com.examly.springapp.model.Appointment;

public interface AppointmentService {
    Appointment addAppointment(Appointment appointment);
    List<Appointment> getAllAppointments();
    Appointment getAppointmentById(Long appointmentId);
    Appointment updateAppointment(Long appointmentId, Appointment newDetails);
    List<Appointment> getAppointmentsByStatus(String status);
    Appointment deleteAppointment(Long appointmentId);
}