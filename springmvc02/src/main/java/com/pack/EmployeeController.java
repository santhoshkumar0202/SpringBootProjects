package com.pack;

import java.util.Scanner;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EmployeeController {


	@RequestMapping("/")
	String startup() {
		return "start";
	}
	@RequestMapping("/submit")
	String output() {
		return "output";
	}
	
}
