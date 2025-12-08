package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Claim {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String dateOfSubmission;
	
	private String status;
	
	private String reason;
	
	@OneToOne
	@JoinColumn(name="policy_id")
	private Policy linkedPolicy;
	
	@OneToOne
	@JoinColumn(name="physician_id")
	private Physician physician;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	public Claim() {
		
	}

	public Claim(Integer id, String dateOfSubmission, String status, String reason, Policy linkedPolicy,
			Physician physician, User user) {
		super();
		this.id = id;
		this.dateOfSubmission = dateOfSubmission;
		this.status = status;
		this.reason = reason;
		this.linkedPolicy = linkedPolicy;
		this.physician = physician;
		this.user = user;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDateOfSubmission() {
		return dateOfSubmission;
	}

	public void setDateOfSubmission(String dateOfSubmission) {
		this.dateOfSubmission = dateOfSubmission;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Policy getLinkedPolicy() {
		return linkedPolicy;
	}

	public void setLinkedPolicy(Policy linkedPolicy) {
		this.linkedPolicy = linkedPolicy;
	}

	public Physician getPhysician() {
		return physician;
	}

	public void setPhysician(Physician physician) {
		this.physician = physician;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	

}
