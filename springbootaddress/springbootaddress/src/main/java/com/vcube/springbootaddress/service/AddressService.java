package com.vcube.springbootaddress.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.springbootaddress.model.AddressModel;
import com.vcube.springbootaddress.repo.AddressRepo;
import com.vcube.springbootaddress.respo.AddressResponse;
@Service
public class AddressService {

	@Autowired
	AddressRepo addressRepo;

	@Autowired
	ModelMapper modelMapper;

	public AddressModel createAddress(AddressModel addr) {

		return addressRepo.save(addr);
	}

	public AddressResponse getAddressById(int id) throws Exception {

		AddressModel address = addressRepo.findById(id).orElseThrow(()-> new Exception("not found"));

		AddressResponse addressRes = modelMapper.map(address, AddressResponse.class);
		return addressRes;
	}

}
