package com.Vcube.springBootproject1.contollers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Vcube.springBootproject1.Models.Student_dto;

@RestController
@RequestMapping("/api/v2/")

public class SampleController {

//	@GetMapping("/")
	String Home() {
		return "hello Welcome to my fist Springboot project";
	}

	@GetMapping("GetStDetails")
	Student_dto second() {
		return new Student_dto(1, "kiran", 25);
	}
}
