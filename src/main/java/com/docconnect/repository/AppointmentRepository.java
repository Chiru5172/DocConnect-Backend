package com.docconnect.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.docconnect.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	List<Appointment> findByUserId(Long userId);
}
