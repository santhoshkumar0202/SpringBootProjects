package com.vcube.springbootemployee.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.vcube.springbootemployee.util.Interceptor;

@Configuration
public class InterceptorRegistry implements WebMvcConfigurer {

	@Override
	public void addInterceptors(org.springframework.web.servlet.config.annotation.InterceptorRegistry registry) {
		// TODO Auto-generated method stub
		registry.addInterceptor(new Interceptor())
		.addPathPatterns("/api/v1/**")
		.excludePathPatterns("/api/v1/auth/**");
	}
}
