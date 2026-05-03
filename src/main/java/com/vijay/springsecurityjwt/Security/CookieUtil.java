package com.vijay.springsecurityjwt.Security;

import org.springframework.http.ResponseCookie;

public class CookieUtil {
	

	    public static ResponseCookie createRefreshCookie(String token) {
	        return ResponseCookie.from("refreshToken", token)
	                .httpOnly(true)
	                .secure(true)
	                .path("/api/v1/auth/refresh")
	                .maxAge(7 * 24 * 60 * 60)       // age is 7 days
	                .sameSite("Strict")
	                .build();
	    }

	    public static ResponseCookie deleteCookie() {
	        return ResponseCookie.from("refreshToken", "")
	                .httpOnly(true)
	                .secure(true)
	                .path("/api/v1/auth/refresh")
	                .maxAge(0) // age is 0 , so cookie is removed
	                .build();
	    }
	}


