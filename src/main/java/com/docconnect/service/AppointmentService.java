package com.docconnect.service;

import com.docconnect.entity.Appointment;
import com.docconnect.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Book appointment
    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus("Booked");
        return appointmentRepository.save(appointment);
    }

    // Get appointments for specific user
    public List<Appointment> getUserAppointments(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    // Get all appointments (Admin)
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Delete appointment
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
