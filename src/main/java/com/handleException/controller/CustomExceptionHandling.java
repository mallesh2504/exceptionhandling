package com.handleException.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomExceptionHandling {
	
	@GetMapping("/customhandle")
	public String welcome() {
		int a=0;
		int j=10/a;
		return "custom exception";
	}
	
	@ExceptionHandler(ArithmeticException.class)
	public ResponseEntity<String> handleArithmeticException(ArithmeticException ex){
        return new ResponseEntity<>("Handled ArithmeticException: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
