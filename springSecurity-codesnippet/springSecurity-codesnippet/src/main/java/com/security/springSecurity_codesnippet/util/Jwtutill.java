package com.security.springSecurity_codesnippet.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class Jwtutill {

	//for this added dependecy of jjwt -imp,jakson,api three of them
	private final long expiretime = 1000 * 60 * 60;
	private final String secret = "mysecret-pass-key-15dasdasasassdasasdasda";
	private SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());

	public String generatetoken(String username) {

		
		log.info(new Date().toString());
//		System.out.println(Base64.getEncoder().encodeToString(key.getEncoded()));		
		log.info(new Date().toString());
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expiretime))
//.signWith(key, SignatureAlgorithm.HS256)  no neeed of signature based on hmackhashkey based it will choose algo
				.signWith(key)
				.compact();

	}
	
	
	public  Claims claimtoken(String token) {
		  
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getBody();
	}
	
	public String getUsername(String token) {
		
		String username=claimtoken(token).getSubject();
		return  username;
		
	}
	public boolean validateToken(String username,UserDetails userdetails,String token ) {
		
		return (username.equals(userdetails.getUsername()) && !isTokenExpired(token));
	}
	
	public boolean isTokenExpired(String token) {
		return claimtoken(token).getExpiration().before(new Date());
	}
}
