package com.Hospital.Management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="appoinment")
public class Appoinment {
   
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private int id;
	 
	 private int patientid;
	 
	 private int doctorid;
	 
	 private  String date;

	 public Appoinment() {
		super();
		// TODO Auto-generated constructor stub
	 }

	 public Appoinment(int patientid, int doctorid, String date) {
		super();
		
		this.patientid = patientid;
		this.doctorid = doctorid;
		this.date = date;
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

	 public int getDoctorid() {
		 return doctorid;
	 }

	 public void setDoctorid(int doctorid) {
		 this.doctorid = doctorid;
	 }

	 public String getDate() {
		 return date;
	 }

	 public void setDate(String date) {
		 this.date = date;
	 }
	 
	 
}
