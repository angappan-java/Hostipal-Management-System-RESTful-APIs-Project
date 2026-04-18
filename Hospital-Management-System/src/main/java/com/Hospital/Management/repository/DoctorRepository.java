package com.Hospital.Management.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.Management.model.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Integer> {

	
  
	 
}
