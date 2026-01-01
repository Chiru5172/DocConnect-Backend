package com.docconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.docconnect.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
