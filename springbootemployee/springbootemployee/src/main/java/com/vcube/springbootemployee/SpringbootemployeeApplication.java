package com.vcube.springbootemployee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringbootemployeeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootemployeeApplication.class, args);
	}

}
