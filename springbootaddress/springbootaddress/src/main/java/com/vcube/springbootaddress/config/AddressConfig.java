package com.vcube.springbootaddress.config;

import java.beans.BeanProperty;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AddressConfig {

	@Bean
	ModelMapper getMapper() {
		return new ModelMapper();
	}
	
}
