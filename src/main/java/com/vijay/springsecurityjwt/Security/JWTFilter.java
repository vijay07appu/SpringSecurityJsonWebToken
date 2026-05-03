package com.vijay.springsecurityjwt.Security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.vijay.springsecurityjwt.entity.User;
import com.vijay.springsecurityjwt.repository.UserRepository;
import com.vijay.springsecurityjwt.service.CustomUserDetailsService;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JWTFilter extends OncePerRequestFilter{
	@Autowired
	JWTUtil jwtUtil;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	CustomUserDetailsService userDetailsService;
	
	 @Override
	    protected void doFilterInternal(HttpServletRequest request,
	                                   HttpServletResponse response,
	                                   FilterChain chain)
	            throws ServletException, IOException {
		 
		 System.out.println("I am inside jwtfilter");

	        String header = request.getHeader("Authorization");

	        if (header != null && header.startsWith("Bearer ")) {

	            String token = header.substring(7);
	            String username = jwtUtil.extractUsername(token);
	            System.out.println("name is "+username);

	            

	            if (username != null  &&
	                    SecurityContextHolder.getContext().getAuthentication() == null) {
	            	
	            	UserDetails userDetails =
	                        userDetailsService.loadUserByUsername(username);
	            	System.out.println("userDetails name is "+userDetails.getUsername());
	            	System.out.println("userDetails authority is "+userDetails.getAuthorities());
	                var auth = new UsernamePasswordAuthenticationToken(
	                		userDetails,
	                        null,
	                        userDetails.getAuthorities());
	                
	                SecurityContextHolder.getContext().setAuthentication(auth);
	            }
	        }
            System.out.println("I am going next");
	        chain.doFilter(request, response);
	    }

}
