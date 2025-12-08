package com.example.demo.model;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	private String dateOfBirth;
	
	private String insuranceMemberId;
	
	private String contactNumber;
	
	private String emailAddress;
	
	@OneToMany(mappedBy = "user")
	private List<Policy> policies;
	
	private String username;
	
	private String password;
	
	@OneToMany(mappedBy = "user")
	private List<Claim> claims;
	
	public User() {
		
	}

	public User(Integer id, String name, String dateOfBirth, String insuranceMemberId, String contactNumber,
			String emailAddress, List<Policy> policies, String username, String password, List<Claim> claims) {
		super();
		this.id = id;
		this.name = name;
		this.dateOfBirth = dateOfBirth;
		this.insuranceMemberId = insuranceMemberId;
		this.contactNumber = contactNumber;
		this.emailAddress = emailAddress;
		this.policies = policies;
		this.username = username;
		this.password = password;
		this.claims = claims;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getInsuranceMemberId() {
		return insuranceMemberId;
	}

	public void setInsuranceMemberId(String insuranceMemberId) {
		this.insuranceMemberId = insuranceMemberId;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public List<Policy> getPolicies() {
		return policies;
	}

	public void setPolicies(List<Policy> policies) {
		this.policies = policies;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<Claim> getClaims() {
		return claims;
	}

	public void setClaims(List<Claim> claims) {
		this.claims = claims;
	}


}
