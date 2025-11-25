package com.security.springSecurity_codesnippet.service;

import com.security.springSecurity_codesnippet.model.Role;
import com.security.springSecurity_codesnippet.model.Security_model;
import com.security.springSecurity_codesnippet.repo.User_security_repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitalizer {

	private final User_security_repo user_security_repo;
	@Autowired
	private PasswordEncoder passwordEncoder;

	AdminInitalizer(User_security_repo user_security_repo) {
		this.user_security_repo = user_security_repo;
	}

	@Bean
	CommandLineRunner createAdminUser(User_security_repo user_security_repo, PasswordEncoder passwordEncoder) {
		return args -> {

			if (user_security_repo.findByusername("user").isEmpty()) {
				Security_model user = new Security_model();
				user.setUsername("user");
				user.setPassword(passwordEncoder.encode("user1234"));
				user.setRole(Role.User);
				user_security_repo.save(user);

			}
			;
		};

	}
}
