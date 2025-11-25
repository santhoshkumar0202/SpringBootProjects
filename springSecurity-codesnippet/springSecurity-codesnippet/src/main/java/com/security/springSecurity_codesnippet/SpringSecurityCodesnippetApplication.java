package com.security.springSecurity_codesnippet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication
@EnableAutoConfiguration
public class SpringSecurityCodesnippetApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityCodesnippetApplication.class, args);
	}

}
