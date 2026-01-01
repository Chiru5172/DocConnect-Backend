package com.docconnect.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Doctor {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String degree;
    private String specialization;
    private String hospital;
    private String hospitalNumber;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getHospital() {
		return hospital;
	}
	public void setHospital(String hospital) {
		this.hospital = hospital;
	}
	public String getHospitalNumber() {
		return hospitalNumber;
	}
	public void setHospitalNumber(String hospitalNumber) {
		this.hospitalNumber = hospitalNumber;
	}
	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", degree=" + degree + ", specialization=" + specialization
				+ ", hospital=" + hospital + ", hospitalNumber=" + hospitalNumber + "]";
	}
	public Doctor(Long id, String name, String degree, String specialization, String hospital, String hospitalNumber) {
		super();
		this.id = id;
		this.name = name;
		this.degree = degree;
		this.specialization = specialization;
		this.hospital = hospital;
		this.hospitalNumber = hospitalNumber;
	}
	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}
}
