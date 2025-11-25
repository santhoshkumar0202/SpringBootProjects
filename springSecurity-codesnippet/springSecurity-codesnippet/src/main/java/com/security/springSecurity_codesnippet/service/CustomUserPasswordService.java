package com.security.springSecurity_codesnippet.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.security.springSecurity_codesnippet.repo.User_security_repo;

@Service
public class CustomUserPasswordService  implements UserDetailsService{

	
	@Autowired
	User_security_repo user_security_repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
	
		
		return  user_security_repo.findByusername(username).orElseThrow(()-> new RuntimeException("not found"));
	}

	

}
