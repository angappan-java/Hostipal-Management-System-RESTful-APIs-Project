package com.Hospital.Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Hospital.Management.model.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill,Integer> {

}
