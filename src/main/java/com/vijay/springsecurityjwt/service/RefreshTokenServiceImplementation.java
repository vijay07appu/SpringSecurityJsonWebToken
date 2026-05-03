package com.vijay.springsecurityjwt.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.apache.commons.codec.digest.DigestUtils;  

import com.vijay.springsecurityjwt.entity.RefreshToken;
import com.vijay.springsecurityjwt.repository.RefreshTokenRepository;

import jakarta.transaction.Transactional;

@Service 
public class RefreshTokenServiceImplementation implements RefreshTokenService {
	
	
	    @Autowired
	    private RefreshTokenRepository repo;
	    
	   

	    private final long REFRESH_EXP = 7 * 24 * 60 * 60 * 1000; // 7 days

	    public String createRefreshToken(Long userId) {
	        String rawToken = UUID.randomUUID().toString();

	        RefreshToken token = new RefreshToken();
	        token.setUserId(userId);
	        token.setTokenHash(hash(rawToken));
	        token.setExpiryDate(Instant.now().plusMillis(REFRESH_EXP));
	        token.setRevoked(false);
	        System.out.println("hash token stored in db is "+hash(rawToken));
	        repo.save(token);
	        return rawToken;
	    }

	    public RefreshToken validate(String rawToken) {
	        String hash = hash(rawToken);
	        System.out.println("hash token in validate is "+hash);

	        RefreshToken token = repo.findByTokenHashAndRevokedFalse(hash);
	        System.out.println("token is "+token);
	        if(token==null)
	        {
	                throw new RuntimeException("Invalid refresh token");
	        }

	        if (token.getExpiryDate().isBefore(Instant.now())) {
	            throw new RuntimeException("Refresh token expired");
	        }

	        return token;
	    }
        @Transactional
	    public void revokeAllUserTokens(Long userId) {
	    	System.out.println("i am inside revoke");
	        repo.deleteByUserId(userId);
	        System.out.println("deleted successfully");
	    }

	    public String hash(String token) {
	        return DigestUtils.sha256Hex(token);
	    }
	

}
