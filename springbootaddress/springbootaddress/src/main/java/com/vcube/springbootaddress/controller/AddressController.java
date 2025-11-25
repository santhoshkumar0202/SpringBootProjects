package com.vcube.springbootaddress.controller;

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

import com.vcube.springbootaddress.model.AddressModel;
import com.vcube.springbootaddress.respo.AddressResponse;
import com.vcube.springbootaddress.service.AddressService;

@RestController
@RequestMapping("/api/v1")
public class AddressController {

	@Autowired
	AddressService addressService;

	@PostMapping("/createAddress")
	AddressModel createAddress(@RequestBody AddressModel address) {
		return addressService.createAddress(address);
	}

	@GetMapping("/getAddressById/{eid}")

	ResponseEntity<?> GetAddressById(@PathVariable("eid") int eid) {
		try {
			System.out.println("entered in the jungle");

			AddressResponse add = addressService.getAddressById(eid);
			return ResponseEntity.status(HttpStatus.OK).body(add);
		} catch (Exception e) {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}

	}

}
