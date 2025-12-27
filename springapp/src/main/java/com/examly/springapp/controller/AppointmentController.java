package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment){
        Appointment added=appointmentService.addAppointment(appointment);
        if(added != null){
            return new ResponseEntity<> (added, HttpStatus.CREATED);
        }
        else{
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments(){
        List<Appointment> get=appointmentService.getAllAppointments();
        if(!get.isEmpty()){
            return new ResponseEntity<> (get, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id){
        Appointment get=appointmentService.getAppointmentById(id);
        if(get != null){
            return new ResponseEntity<> (get, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment){
        Appointment get=appointmentService.updateAppointment(id, appointment);
        if(get != null){
            return new ResponseEntity<> (get, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus( @PathVariable String status) { 
        List<Appointment> list = appointmentService.getAppointmentsByStatus(status); 
        if (!list.isEmpty()) {
            return new ResponseEntity<>(list, HttpStatus.OK);
        } 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
         
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Appointment> deleteAppointment(@PathVariable Long id) { 
        Appointment deleted = appointmentService.deleteAppointment(id); 
        if (deleted != null) { 
            return new ResponseEntity<>(deleted, HttpStatus.OK); 
        } 
        return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
    }
}
