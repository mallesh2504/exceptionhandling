package com.handleException.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ThirdController {
	
	@GetMapping("/outofbound")
	public String outofbound() {
		int a[]=new int[90];
		int j=a[100];
		return "Out of bound";
	}
}
