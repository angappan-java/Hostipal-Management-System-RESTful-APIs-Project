package com.Hospital.Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.Management.model.Appoinment;

@Repository
public interface AppoinmentRepository extends JpaRepository<Appoinment,Integer>{

}
