package com.Hospital.Management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.Management.model.Patient;
import com.Hospital.Management.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	   @Autowired
	   private PatientService patientservice;
	   
    
	   @GetMapping("/")
	   public String welcome() {
		   return "Welcome To Our Hospital";
	   }
	   @PostMapping("/create")
	   public ResponseEntity<Patient> savepatient(@RequestBody Patient patient) {
		   System.out.println(patient);
		  return  new ResponseEntity<>(patientservice.savepatient(patient),HttpStatus.CREATED);
	   }
	   
	   @GetMapping("/getpatients")
	   public ResponseEntity<List<Patient>> getall(){
		 
		   return new ResponseEntity<>(patientservice.getallpatient(),HttpStatus.ACCEPTED);
	   }
	   
	   @GetMapping("/getpatients/{id}")
	   public Patient getbypatient(@PathVariable int id) {
		   return patientservice.getbyid(id);
	   }
	   
	   @PutMapping("/updatepatient/{id}")
	   public ResponseEntity<Patient> updatepatient(@PathVariable int id,@RequestBody Patient patient){
		    try {
		    	Patient pt=patientservice.updatepatient(id, patient);
		    	return new ResponseEntity<>(pt,HttpStatus.ACCEPTED);
		    }catch(Exception e) {
		    	return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		    }
	   }
	   @DeleteMapping("/delete/{id}")
	   public String deletetpatient(@PathVariable int id) {
		     patientservice.deletepatient(id);
		     return "This Patient Id["+id+"] Is Deleted....";
	   }
	   
	   @GetMapping("/page")
	   public ResponseEntity<Page<Patient>> getpage(@RequestParam int page,@RequestParam int size){
		   return new ResponseEntity<Page<Patient>>(patientservice.getpatientpage(page, size),HttpStatus.OK);
	   }
	   
	           
}
