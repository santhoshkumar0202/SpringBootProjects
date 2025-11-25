package com.security.springSecurity_codesnippet.controller;

import java.io.ObjectInputFilter.Status;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.security.springSecurity_codesnippet.model.Authentication_model;
import com.security.springSecurity_codesnippet.util.Jwtutill;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class AuthController {

	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	Jwtutill jwtutill;

	@PostMapping("/authentication")
	ResponseEntity<?> doAuthenticate(@RequestBody Authentication_model authentication_model) {
		System.out.println("logged entered");
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
					authentication_model.getUsername(), authentication_model.getPassword()));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("unauthorized or invalid credentials");
		}

		return ResponseEntity.status(HttpStatus.OK).body(jwtutill.generatetoken(authentication_model.getUsername()));

	}

}
