package com.vcube.springbootproject02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
// it is combinnation of enable auto configuration and component-scan
public class Springbootproject02Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Springbootproject02Application.class, args);
		Student student1 = context.getBean(Student.class);
		System.out.println(student1.getName());
		System.out.println(student1.getR_no());
		student1.getComputer().getInformation();
	}

}
