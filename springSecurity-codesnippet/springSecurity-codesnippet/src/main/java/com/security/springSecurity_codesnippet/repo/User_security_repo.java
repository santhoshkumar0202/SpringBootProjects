package com.security.springSecurity_codesnippet.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.springSecurity_codesnippet.model.Security_model;

@Repository
public interface User_security_repo extends JpaRepository<Security_model, Integer> {

	Optional<Security_model> findByusername(String username); 
	
}
