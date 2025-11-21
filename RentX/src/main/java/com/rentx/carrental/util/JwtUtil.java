package com.rentx.carrental.util;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.rentx.carrental.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	private String secretkey = "ourSecretKey";
	private long expirationMs = 86400000;

	public String generateToken(User user) {
		return Jwts.builder()
				.setSubject(user.getUsername())
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expirationMs))
				.signWith(SignatureAlgorithm.HS256, secretkey)
				.compact();

	}

	

}
