package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Policy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	private Double amountInsured;
	
	private Double costPerAnnum;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	public Policy() {
		
	}



	public Policy(Integer id, String name, Double amountInsured, Double costPerAnnum, User user) {
		super();
		this.id = id;
		this.name = name;
		this.amountInsured = amountInsured;
		this.costPerAnnum = costPerAnnum;
		this.user = user;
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

	public Double getAmountInsured() {
		return amountInsured;
	}

	public void setAmountInsured(Double amountInsured) {
		this.amountInsured = amountInsured;
	}

	public Double getCostPerAnnum() {
		return costPerAnnum;
	}

	public void setCostPerAnnum(Double costPerAnnum) {
		this.costPerAnnum = costPerAnnum;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	
	

}
