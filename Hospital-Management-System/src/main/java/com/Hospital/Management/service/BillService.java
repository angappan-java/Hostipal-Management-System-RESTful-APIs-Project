package com.Hospital.Management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Hospital.Management.model.Bill;
import com.Hospital.Management.repository.BillRepository;

@Service
public class BillService {
      
	  @Autowired
	  private BillRepository billrepo;
	  
	  public Bill savebill(Bill bill) {
		  return billrepo.save(bill);
	  }
	  
	  public List<Bill> getall(){
		  return billrepo.findAll();
	  }
	  
	  public Bill getbyid(int id) {
		  Optional<Bill> bill=billrepo.findById(id);
		  if(bill.isPresent()) {
			  Bill billlist=bill.get();
			  return billlist;
		  }else {
			  throw new RuntimeException("This Bill Id Is Not Found....");
		  }
	  }
	  
	  public Page<Bill> getpage(int page,int size){
		  Pageable pageable=PageRequest.of(page, size);
		  return billrepo.findAll(pageable);
	  }
}

