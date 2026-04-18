package com.Hospital.Management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Hospital.Management.model.Appoinment;
import com.Hospital.Management.repository.AppoinmentRepository;



@Service

public class AppoinmentService {
      @Autowired
	  private AppoinmentRepository appoinmentrepo;
	
	   public Appoinment saveappoinment(Appoinment appoinment) {
			  return appoinmentrepo.save(appoinment);
	   }	   
	   public List<Appoinment> getall(){
		   return appoinmentrepo.findAll();
	   }
	   
	   public Appoinment getbyid(int id) {
		   Optional<Appoinment> app=appoinmentrepo.findById(id);
		   if(app.isPresent()) {
			   Appoinment appoinment=app.get();
			   return appoinment;
		   }else {
			   throw new RuntimeException("This Appoinment Id Not Found...");
		   }
	   }
	   
	   public Appoinment updateappoinment(int id,Appoinment appo) {
		   Optional<Appoinment> app=appoinmentrepo.findById(id);
		   if(app.isPresent()) {
			   Appoinment appoinment=app.get();
			   appoinment.setPatientid(appo.getPatientid());
			   appoinment.setDoctorid(appo.getDoctorid());
			   appoinment.setDate(appo.getDate());
			  
			 return  appoinmentrepo.save(appoinment);
		   }else {
			   throw new RuntimeException("This Appoinment Id Not Found...");
		   }
	   }
	   
	   public void deleteappoinment(int id) {
		   Optional<Appoinment> app=appoinmentrepo.findById(id);
		   if(app.isPresent()) {
			   Appoinment appoinment=app.get();
			   appoinmentrepo.delete(appoinment);
		   }
			
	   }
	   
	   public Page<Appoinment> getpage(int page,int size){
		   Pageable pageable=PageRequest.of(page, size);
		   return appoinmentrepo.findAll(pageable);
	   }
}
		   
	   
