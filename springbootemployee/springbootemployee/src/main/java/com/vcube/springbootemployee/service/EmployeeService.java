
package com.vcube.springbootemployee.service;

import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vcube.springbootemployee.model.Employee;
import com.vcube.springbootemployee.repo.EmployeeRepo;
import com.vcube.springbootemployee.response.AddressResponse;
import com.vcube.springbootemployee.response.EmployeeResponse;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeService {

//	private final SpringbootemployeeApplication springbootemployeeApplication;

	@Autowired
	private EmployeeRepo employeeRepo;
	@Autowired
	private ModelMapper mapper;
	@Autowired
	private RestTemplate restTemplate;

	public Employee createEmployee(Employee e) {
		return employeeRepo.save(e);
	}

	// get employees
	public List<Employee> getEmployees() {
		List<Employee> elist = new ArrayList<Employee>();
		elist = employeeRepo.findAll();
		return elist;
	}

	// update
	public Employee update(Employee e) {

		return employeeRepo.save(e);
	}

	// get employee by id
	public EmployeeResponse getEmployeeById(int id) {
		System.out.println(id + " here");
		Optional<Employee> e = employeeRepo.findById(id);
		log.warn(e.toString());
		log.debug(e.toString());
		log.info(e.toString());
		log.trace("started get  employeebyid");
		log.error("hello");
		EmployeeResponse e2 = mapper.map(e, EmployeeResponse.class);
		AddressResponse e1 = restTemplate.getForObject("http://localhost:8181/api/v1/getAddressById/{id}",
				AddressResponse.class, id);

		e2.setAddressResponse(e1);
		return e2;

	}

	public Employee updateEmployeeById(int id, Employee e) {
		Employee emp = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("user not found"));

		return employeeRepo.save(e);
	}

	public void deleteEmployee(int id) {
		employeeRepo.deleteById(id);
	}

}
