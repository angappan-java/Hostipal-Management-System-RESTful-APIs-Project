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

import com.Hospital.Management.model.Appoinment;
import com.Hospital.Management.service.AppoinmentService;

@RestController
@RequestMapping("/doctor/appoinment")
public class AppoinmentController {
      
	   @Autowired
	   private AppoinmentService appoinmentservice;
	    
	   @PostMapping("/create")
	   public ResponseEntity<Appoinment> saveappoinment(@RequestBody Appoinment appoinment){
		   return new ResponseEntity<>(appoinmentservice.saveappoinment(appoinment),HttpStatus.CREATED);
	   }
	   @GetMapping("/getall")
	   public ResponseEntity<List<Appoinment>> getappoinment(){
		   return new ResponseEntity<>(appoinmentservice.getall(),HttpStatus.OK);
	   }
	   @GetMapping("/getappoinment/{id}")
	   public Appoinment getbyid(@PathVariable int id) {
	       return appoinmentservice.getbyid(id);
	   }
	   @PutMapping("/update/{id}")
	   public ResponseEntity<Appoinment> updateappoinment(@PathVariable int id,@RequestBody Appoinment appoinment){
		   return new ResponseEntity<>(appoinmentservice.updateappoinment(id,appoinment),HttpStatus.ACCEPTED);
	   }
	   @DeleteMapping("/delete/{id}")
	   public String deleteappoinment(@PathVariable int id) {
		   appoinmentservice.deleteappoinment(id);
		   return "This Appoinment Id["+id+"] is Deleted....";
	   }
	   @GetMapping("/page")
	   public ResponseEntity<Page<Appoinment>> getpage(@RequestParam int page,@RequestParam int size){
		   return new ResponseEntity<Page<Appoinment>>(appoinmentservice.getpage(page, size),HttpStatus.OK);
	   }
	  
	 
}
