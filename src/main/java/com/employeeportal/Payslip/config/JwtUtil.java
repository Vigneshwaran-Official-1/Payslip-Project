package com.employeeportal.Payslip.config;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.employeeportal.Payslip.entity.Roles;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtUtil {
	
	private final String SECRET_KEY = "vigneshwaran-debugiz-technologies";
	
	public String generateToken(String username, Roles role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 5)) 
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }
	
	 public boolean validateToken(String token) {
	        try {
	            Jwts.parserBuilder()
	                .setSigningKey(SECRET_KEY.getBytes())
	                .build()
	                .parseClaimsJws(token);
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	 
	 
	 public String extractUsername(String token) {
	        return Jwts.parserBuilder()
	            .setSigningKey(SECRET_KEY.getBytes())
	            .build()
	            .parseClaimsJws(token)
	            .getBody()
	            .getSubject();
	    }
}
