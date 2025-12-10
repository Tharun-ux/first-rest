package com.tcs.boot.handler;



import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(value= {IllegalArgumentException.class})
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<Map<String,MyErrorResponse>> handleHandler(IllegalArgumentException ex){
		
		MyErrorResponse response=new MyErrorResponse();
		response.setErrCode("400");
		response.setMessage(ex.getMessage());
		
		Map<String,MyErrorResponse> errorMap=new HashMap<>();
		errorMap.put("error", response);
		return ResponseEntity.status(400).body(errorMap);
	}
}