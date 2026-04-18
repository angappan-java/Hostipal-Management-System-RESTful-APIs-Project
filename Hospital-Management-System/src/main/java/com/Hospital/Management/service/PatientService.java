package com.Hospital.Management.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.Hospital.Management.model.Patient;
import com.Hospital.Management.repository.PatientRepository;

@Service
public class PatientService {

	   @Autowired
	   private PatientRepository patientrepo;
	   
	   public Patient savepatient(Patient patient) {
		   
		   return patientrepo.save(patient);
	   }
	   
	   public List<Patient> getallpatient(){
		   return patientrepo.findAll();
	   }
	   
	   public Patient getbyid(int id) {
		   Optional<Patient> opt=patientrepo.findById(id);
		   if(opt.isPresent()) {
			   Patient pat=opt.get();
			   return pat;
		   }else {
			   throw new RuntimeException("This Patient Id Is Not Found....");
		   }
		   
	   }
	   public Patient updatepatient(int id,Patient patient) 
	   {
		   Optional<Patient> opt=patientrepo.findById(id);
		   if(opt.isPresent()) {
			   Patient pt=opt.get();
			   pt.setName(patient.getName());
			   pt.setAge(patient.getAge());
			   pt.setPhonenumber(patient.getPhonenumber());
			   pt.setAddress(patient.getAddress());
			   
			   return patientrepo.save(pt);
			   
		   }else {
			   throw new RuntimeException("This Patient Id Is Not Found....");
		   }
	   }
	   
	   public void deletepatient(int id) {
		   Optional<Patient> opt=patientrepo.findById(id);
		   if(opt.isPresent()) {
			   Patient pt=opt.get();
			   patientrepo.delete(pt);
		   }
	   }
	   
	   public Page<Patient> getpatientpage(int page,int size){
		    Pageable pagable=PageRequest.of(page, size);
		    return patientrepo.findAll(pagable);
	   }
}
