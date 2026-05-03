package com.vijay.springsecurityjwt.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.springsecurityjwt.entity.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{
	RefreshToken findByTokenHashAndRevokedFalse(String tokenHash);
    void deleteByUserId(Long userId);

}
