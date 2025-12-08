package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.model.HealthcareProvider;
import com.example.demo.repository.HealthcareProviderRepository;

@SpringBootApplication
public class InternshipProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(InternshipProjectApplication.class, args);
	}

	
	@Bean
	CommandLineRunner initData(HealthcareProviderRepository hpRepo) {
		
		return args -> {
			HealthcareProvider hp = new HealthcareProvider();
            hp.setName("Changi Hospital");
            hp.setAddress("123 Main Street");
            hp.setContactNumber("61234567");
            hp = hpRepo.save(hp);

		};
	}
	
}
