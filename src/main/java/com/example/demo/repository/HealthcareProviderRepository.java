package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.HealthcareProvider;

public interface HealthcareProviderRepository extends JpaRepository<HealthcareProvider, Integer>{

}
