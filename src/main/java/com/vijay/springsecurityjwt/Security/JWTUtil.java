package com.vijay.springsecurityjwt.Security;


import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vijay.springsecurityjwt.entity.User;
import com.vijay.springsecurityjwt.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {
	
	@Autowired
	UserRepository userRepository;
	
	 private final String SECRET = "mysecretkeymysecretkeymysecretkey123"; // min 32 chars
	    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

	    public String generateToken(String username) {
	    	User user=userRepository.findByUsername(username);
	        return Jwts.builder()
	                .setSubject(user.getUsername())
	                .claim("role", user.getRole().name())
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + 1000*60)) 
	                .signWith(key)
	                .compact();
	    }
	    public String generateAccessToken(String username) {
	    	User user=userRepository.findByUsername(username);
	        return Jwts.builder()
	                .setSubject(user.getUsername())
	                .claim("role", user.getRole().name())
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + 1*1000*60)) 
	                .signWith(key)
	                .compact();
	    }

	    public String extractUsername(String token) {
	        return getClaims(token).getSubject();
	    }

	    public String extractRole(String token) {
	        return getClaims(token).get("role", String.class);
	    }

	    private Claims getClaims(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(key)
	                .build()
	                .parseClaimsJws(token)
	                .getBody();
	    }
	    
	    public boolean isValid(String token) {
	        try {
	            extractUsername(token);
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }

}
