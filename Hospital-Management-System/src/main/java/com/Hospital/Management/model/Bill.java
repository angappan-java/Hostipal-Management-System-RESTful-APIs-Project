package com.Hospital.Management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bill")
public class Bill {
 
	  @Id
	  @GeneratedValue(strategy=GenerationType.IDENTITY)
	  private int id;
	  
	  private int patientid;
	  
	  private double amount;
	  
	  private String status;
	  
	  private String date;

	  public Bill() {
		super();
		// TODO Auto-generated constructor stub
	  }

	  public Bill(int patientid, double amount, String status,String date) {
		super();
	
		this.patientid = patientid;
		this.amount = amount;
		this.status = status;
		this.date=date;
	  }

	  public int getId() {
		  return id;
	  }

	  public void setId(int id) {
		  this.id = id;
	  }

	  public int getPatientid() {
		  return patientid;
	  }

	  public void setPatientid(int patientid) {
		  this.patientid = patientid;
	  }

	  public double getAmount() {
		  return amount;
	  }

	  public void setAmount(double amount) {
		  this.amount = amount;
	  }

	  public String getStatus() {
		  return status;
	  }

	  public void setStatus(String status) {
		  this.status = status;
	  }

	  public String getDate() {
		  return date;
	  }

	  public void setDate(String date) {
		  this.date = date;
	  }
	  
	  
	  
	 
	  
	  
}
