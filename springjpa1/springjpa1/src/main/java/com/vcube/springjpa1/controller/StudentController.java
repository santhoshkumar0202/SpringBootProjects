package com.vcube.springjpa1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.springjpa1.model.Student;
import com.vcube.springjpa1.repositary.StudentJpaInter;

@RestController
//@RequestMapping("/api/v1")
public class StudentController {
	
	@Autowired
	StudentJpaInter studentjpa;

	
	@PostMapping("/insert")
	String insert(@RequestBody Student student) {
		
		studentjpa.save(student);
		return "hello first jpa";
	}
}
