package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Physician {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	private String licenseNumber;
	
	private String department;
	
	@ManyToOne
	@JoinColumn(name = "Healthcare_Institute")
	private HealthcareProvider healthcareProvider;

	public Physician() {
		
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Physician(Integer id, String name, String licenseNumber, String department,
			HealthcareProvider healthcareProvider) {
		super();
		this.id = id;
		this.name = name;
		this.licenseNumber = licenseNumber;
		this.department = department;
		this.healthcareProvider = healthcareProvider;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public HealthcareProvider getHealthcareProvider() {
		return healthcareProvider;
	}

	public void setHealthcareProvider(HealthcareProvider healthcareProvider) {
		this.healthcareProvider = healthcareProvider;
	} 

	
	
	
	
}
