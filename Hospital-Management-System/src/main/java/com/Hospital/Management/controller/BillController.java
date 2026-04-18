package com.Hospital.Management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.Management.model.Bill;
import com.Hospital.Management.service.BillService;

@RestController
@RequestMapping("/doctor/bill")
public class BillController {
  
	  @Autowired 
	  private BillService billservice;
	  
	  @PostMapping("/create")
	  public ResponseEntity<Bill> savebill(@RequestBody Bill bill){
		  return new ResponseEntity<>(billservice.savebill(bill),HttpStatus.CREATED);
	  }
	  
	  @GetMapping("/getbill/{id}")
	  public Bill getbybill(@PathVariable int id) {
		  return billservice.getbyid(id);
	  }
	  
	  @GetMapping("/getallbill")
	  public ResponseEntity<List<Bill>> getbill(){
		  return new ResponseEntity<>(billservice.getall(),HttpStatus.OK);
	  }
	  
	  @GetMapping("/page")
	  public ResponseEntity<Page<Bill>> getpage(@RequestParam int page,@RequestParam int size){
		  return new ResponseEntity<Page<Bill>>(billservice.getpage(page, size),HttpStatus.OK);
	  }
}
