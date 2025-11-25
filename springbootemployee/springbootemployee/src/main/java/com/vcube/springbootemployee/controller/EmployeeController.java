package com.vcube.springbootemployee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.springbootemployee.model.Employee;
import com.vcube.springbootemployee.response.EmployeeResponse;
import com.vcube.springbootemployee.service.EmployeeService;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;

	// pending
	// 1.controller 2.mapper from maven which wont be aviable . 3 updating adress
	// class and student response class
	@PostMapping("/createEmployee")
	public Employee CreateEmployee(@RequestBody Employee e) {
		Employee emp = employeeService.createEmployee(e);
		return emp;
	}

	@GetMapping("/getEmployees")
	public List<Employee> getEmployees() {
		return employeeService.getEmployees();
	}

	
	@GetMapping("/getEmployeeById/{eid}")

	public ResponseEntity<?> getEmployeeById(@PathVariable int eid) {
try {
		EmployeeResponse e=employeeService.getEmployeeById(eid);

		
		return ResponseEntity.status(HttpStatus.OK).body(e);
}catch(Exception e) {
	
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
}
	}

	@PostMapping("/deleteEmployeeById/{eid}")

	public void deleteEmployeeById(@PathVariable int eid) {

		employeeService.deleteEmployee(eid);

	}
	@PostMapping("/updateEmployeeById/{eid}")
	
	public Employee updateEmployee(@PathVariable int eid,@RequestBody Employee e) {
		Employee emp= e;
		emp.setEid(eid);
		return employeeService.update(emp);
		
	}
	

}
