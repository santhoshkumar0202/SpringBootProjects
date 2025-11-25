package com.vcube.app_auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/public/hello")
	public String publichello() {
		
		return "this is public end point" ;
	}
	@GetMapping("/private/hello")
	public String privatehello() {
		
		return "this is private end point" ;
	}
	
}
