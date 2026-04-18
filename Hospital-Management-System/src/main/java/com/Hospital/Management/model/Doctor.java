package com.Hospital.Management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="doctor_detail")
public class Doctor {
   
	  @Id
	  @GeneratedValue(strategy=GenerationType.IDENTITY)	  
	  private int id;
	  
	  private String name;
	  
	  private String speciality;

	  public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	  }

	  public Doctor(String name, String speciality) {
		super();
		
		this.name = name;
		this.speciality = speciality;
	  }

	  public int getId() {
		  return id;
	  }

	  public void setId(int id) {
		  this.id = id;
	  }

	  public String getName() {
		  return name;
	  }

	  public void setName(String name) {
		  this.name = name;
	  }

	  public String getSpeciality() {
		  return speciality;
	  }

	  public void setSpeciality(String speciality) {
		  this.speciality = speciality;
	  }
	  
	  
}
