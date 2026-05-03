package com.vijay.springsecurityjwt.service;

import org.springframework.stereotype.Service;

import com.vijay.springsecurityjwt.entity.RefreshToken;


public interface RefreshTokenService {
	
	public String createRefreshToken(Long userId);
	public RefreshToken validate(String rawToken);
	public void revokeAllUserTokens(Long userId);
	public String hash(String token);

}
