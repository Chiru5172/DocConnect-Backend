package com.docconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docconnect.entity.Appointment;
import com.docconnect.repository.AppointmentRepository;

@RestController
@RequestMapping("/appointments")
@CrossOrigin
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        appointment.setStatus("Booked");
        return appointmentRepository.save(appointment);
    }
    
    @PutMapping("/complete/{id}")
    public Appointment markCompleted(@PathVariable Long id) {
        Appointment appt = appointmentRepository.findById(id).orElseThrow();
        appt.setStatus("Completed");
        return appointmentRepository.save(appt);
    }


    @GetMapping("/user/{userId}")
    public List<Appointment> getUserAppointments(@PathVariable Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    @GetMapping("/all")
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        appointmentRepository.deleteById(id);
    }
}
