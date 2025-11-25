package com.vcube.springbootproject02;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Student {

	@Value("santhosh")
	private String name;
	@Value("2")
	private int r_no;
	private Computer computer;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getR_no() {
		return r_no;
	}
	public void setR_no(int r_no) {
		this.r_no = r_no;
	}
	public Computer getComputer() {
		return computer;
	}
	
	@Autowired
	// for saying create bean for specific classs
	// @Quanitfiers("Laptop")
	public void setComputer(Computer computer) {
		this.computer = computer;
	}
	

}
