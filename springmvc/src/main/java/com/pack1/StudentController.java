package com.pack1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentController {
	
	@RequestMapping("/")
	public String getstd() {
		System.out.println("hello");
		return "index1";
	}
	
	@RequestMapping("addStudent")
	public String addStudent(@ModelAttribute("str1") Student crust) {
		return "result";
	}
}
