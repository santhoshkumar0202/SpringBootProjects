package com.security.springSecurity_codesnippet.filter;

import java.io.IOException;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.security.springSecurity_codesnippet.service.CustomUserPasswordService;
import com.security.springSecurity_codesnippet.util.Jwtutill;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	Jwtutill jwtutill;

	@Autowired
	CustomUserPasswordService customUserPasswordService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String autheHeader = request.getHeader("Authorization");
		System.out.println(autheHeader);
		String frontToken = null;
		String username = null;
		System.out.println("afte");
		if (autheHeader != null && autheHeader.startsWith("Bearer ")) {

			frontToken = autheHeader.substring(7);
			username = jwtutill.getUsername(frontToken);
			log.info(username);

		}

//		log.info( username, SecurityContextHolder.getContext().getAuthentication());

		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			log.info("in sec");
			UserDetails userdetails = customUserPasswordService.loadUserByUsername(username);
			log.info("" + jwtutill.validateToken(username, userdetails, frontToken));
			if (jwtutill.validateToken(username, userdetails, frontToken)) {
				log.info("entered valid");
				UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(username, null,
						userdetails.getAuthorities());
				authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authtoken);
			}

		}

		System.out.println("start");

		filterChain.doFilter(request, response);
		System.out.println("end");
	}
}