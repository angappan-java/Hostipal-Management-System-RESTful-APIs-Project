package com.Hospital.Management.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Hospital.Management.model.Doctor;
import com.Hospital.Management.repository.DoctorRepository;

@Service
public class DoctorService {
     @Autowired
	 private DoctorRepository doctorrepo;
	
	 public Doctor savedoctor(Doctor doctor) {
		 return doctorrepo.save(doctor);
	 }
	 public List<Doctor> getalldoctor(){
		 return doctorrepo.findAll();
	 }
	 public Doctor getbyid(int id) {
		 Optional<Doctor> dt=doctorrepo.findById(id);
		 if(dt.isPresent()) {
			 Doctor doctor=dt.get();
			 return doctor;
		 }else {
			 throw new RuntimeException("This Doctor Id["+id+"] Is Not Found...");
		 }
	 }
	 public Doctor upadatedoctor(int id,Doctor doctor) {
		 Optional<Doctor> dt=doctorrepo.findById(id);
		 if(dt.isPresent()) {
			 Doctor doc=dt.get();
			 doc.setName(doctor.getName());
			 doc.setSpeciality(doctor.getSpeciality());
			 return doctorrepo.save(doc);
		 }else {
			 throw new RuntimeException("This Doctor Id["+id+"] Is Not Found...");
		 }
	 }
	 public void deletedoctor(int id) {
		 Optional<Doctor> dt=doctorrepo.findById(id);
		 if(dt.isPresent()) {
			 Doctor doctor=dt.get();
			 doctorrepo.delete(doctor);
		 }
	 }
	 public Page<Doctor> getpage(int page,int size){
		 Pageable pageable=PageRequest.of(page, size);
		 return doctorrepo.findAll(pageable);
	 }
	 
	
}
