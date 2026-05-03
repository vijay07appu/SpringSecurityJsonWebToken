package com.vijay.springsecurityjwt.controllers;


import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.springsecurityjwt.Security.CookieUtil;
import com.vijay.springsecurityjwt.Security.JWTUtil;
import com.vijay.springsecurityjwt.dto.LoginRequestDTO;
import com.vijay.springsecurityjwt.entity.RefreshToken;
import com.vijay.springsecurityjwt.entity.User;
import com.vijay.springsecurityjwt.repository.UserRepository;
import com.vijay.springsecurityjwt.service.RefreshTokenService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	

	    @Autowired private AuthenticationManager authManager;
	    @Autowired private JWTUtil jwtUtil;
	    @Autowired private RefreshTokenService refreshService;
	    @Autowired private UserRepository userRepo;

	    // 🔐 LOGIN
	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody LoginRequestDTO req) {
	    	
	    	System.out.println("I am inside login");

	        authManager.authenticate(
	                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
	        );

	        User user = userRepo.findByUsername(req.getUsername());

	        String accessToken = jwtUtil.generateAccessToken(user.getUsername());
	        String refreshToken = refreshService.createRefreshToken(user.getId());

	        ResponseCookie cookie = CookieUtil.createRefreshCookie(refreshToken);
	        
	        System.out.println("raw token stored in cookie is "+refreshToken);

	        return ResponseEntity.ok()
	                .header(HttpHeaders.SET_COOKIE, cookie.toString())
	                .body(Map.of("accessToken", accessToken));
	    }

	    // 🔄 REFRESH
	    @PostMapping("/refresh")
	    public ResponseEntity<?> refresh(@CookieValue("refreshToken") String refreshToken) {
	    	
	    	System.out.println("cookie refresh token is "+refreshToken);

	        RefreshToken token = refreshService.validate(refreshToken);
	        if(token!=null) {
	        	System.out.println("validate successfull");
	        }

	        Optional<User> optionalUser = userRepo.findById(token.getUserId());
	        
	        User user;
	        if (optionalUser.isPresent()) {
	             user = optionalUser.get();
	             System.out.println("user is present");
	        } else {
	        	throw new RuntimeException("User not found");
	        }

	        // rotation (optional but recommended) , previous tokens will be deleted 
	        refreshService.revokeAllUserTokens(user.getId());
	        String newRefresh = refreshService.createRefreshToken(user.getId());
	        System.out.println("cookie new refresh token is "+newRefresh);

	        String newAccess = jwtUtil.generateAccessToken(user.getUsername());

	        ResponseCookie cookie = CookieUtil.createRefreshCookie(newRefresh);
	        System.out.println("cookie is "+cookie);

	        return ResponseEntity.ok()
	                .header(HttpHeaders.SET_COOKIE, cookie.toString())
	                .body(Map.of("accessToken", newAccess));
	    }

	    // 🚪 LOGOUT
	    @PostMapping("/logout")
	    public ResponseEntity<?> logout(@CookieValue(value = "refreshToken", required = false) String token) {

	        if (token != null) {
	            RefreshToken rt = refreshService.validate(token);
	            refreshService.revokeAllUserTokens(rt.getUserId());
	        }

	        return ResponseEntity.ok()
	                .header(HttpHeaders.SET_COOKIE, CookieUtil.deleteCookie().toString())
	                .build();
	    }
	

}
