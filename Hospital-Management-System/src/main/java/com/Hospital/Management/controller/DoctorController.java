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

import com.Hospital.Management.model.Doctor;
import com.Hospital.Management.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	   @Autowired
	   private DoctorService doctorservice;
   
	   @GetMapping("/")
	   public String Welcome() {
		   return "Welcome Doctor";
	   }
	   @PostMapping("/create")
	   public ResponseEntity<Doctor> savedoctor(@RequestBody Doctor doctor) {
		   return new ResponseEntity<>(doctorservice.savedoctor(doctor),HttpStatus.CREATED);
	   }
	   @GetMapping("/getdoctor")
	   public ResponseEntity<List<Doctor>> getdoctor(){
		   return new ResponseEntity<>(doctorservice.getalldoctor(),HttpStatus.OK);
	   }
	   @GetMapping("/getdoctor/{id}")
	   public Doctor getbydoctor(@PathVariable int id) {
		   return  doctorservice.getbyid(id);
	   }
	   @PutMapping("/update/{id}")
	   public ResponseEntity<Doctor> updatedoctor(@PathVariable int id,@RequestBody Doctor doc) {
		   return new  ResponseEntity<>(doctorservice.upadatedoctor(id, doc),HttpStatus.ACCEPTED);
	   }
	   @DeleteMapping("/delete")
	   public String deletedoctor(@PathVariable int id) {
		   doctorservice.deletedoctor(id);
		   return "This Doctor Id["+id+"] Is deleted...";
	   }
	   @GetMapping("/page")
	   public ResponseEntity<Page<Doctor>> getpage(@RequestParam int page,@RequestParam int size){
		   return new ResponseEntity<Page<Doctor>>(doctorservice.getpage(page, size),HttpStatus.OK);
	   }
	   
}

