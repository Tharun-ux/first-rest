package com.tcs.boot.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.*;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.tags.EditorAwareTag;

import com.tcs.boot.entity.Loan;
import com.tcs.boot.service.LoanService;




@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {
	
	@Autowired
	LoanService service;
	//http://localhost:8085/loan/api/v1.0/create
	@PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Loan> loanApplication(@RequestBody Loan loan) {
		
		
		//return service.addLoan(loan);
		
		//return new ResponseEntity<Loan>(HttpStatus.CREATED);
		Loan newLoan = service.addLoan(loan);
		//return new ResponseEntity<Loan>(newLoan,HttpStatus.OK);
		HttpHeaders headers = new HttpHeaders();
		headers.add("xx-created-by","Tharun");
		headers.add("content-type","application/json");//MIME type
		//return new ResponseEntity<Loan>(newLoan,headers,HttpStatus.OK);
		return ResponseEntity.ok(newLoan);
	}
	
	
	
	@GetMapping("/fetch/{lid}")
	public Loan getLoan(@PathVariable long lid) {
		
		return service.getloan(lid);
//		if(false) {
//			return new ResponseEntity<>(service.getloan(lid),HttpStatus.OK);
//		}else {
//			throw new IllegalArgumentException("Invalid loan id "+lid);
//		}
	}
	
	@GetMapping("/fetch/all") 
	public List<Loan> getLoans() { 
		return service.getLoans(); 
	}
	
	@PutMapping("/modify")
	public Loan doUpdate(@RequestBody Loan loan) {
		return service.update(loan);
	}
	
	@PutMapping("/modify2")
	public Loan doUpdate2(@RequestBody Loan loan) {
		
		return service.update(loan);
	}
	
	@DeleteMapping("remove/{lid}")
	public ResponseEntity<Void> delete(@PathVariable Long lid) {
		service.remove(lid);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	
	
	
//	@ExceptionHandler(value = {IllegalArgumentException.class})
//	@ResponseStatus(HttpStatus.BAD_REQUEST)
//	public ResponseEntity<Map<String,String>> handleHandler(IllegalArgumentException ex){
//		Map<String, String> errorMap = new HashMap<>();
//		errorMap.put("Loanid", ex.getMessage());
//		return ResponseEntity.status(400).body(errorMap);
//	}

}
