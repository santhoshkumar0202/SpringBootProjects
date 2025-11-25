package com.vcube.springbootemployee.filter;

import java.io.IOException;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class CustomFilter implements Filter {


	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		
		HttpServletRequest httpServletRequest=(HttpServletRequest) request;
		System.out.println(httpServletRequest.getRequestURI());
		
		chain.doFilter(httpServletRequest, response);
		
	}

}
