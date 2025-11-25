package com.security.springSecurity_codesnippet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class Security_controller {

	
	@GetMapping({"/hello","/health"})
	String Securitycheck() {
		System.out.println("enter after auth");
		return "healthy";
	}

}
