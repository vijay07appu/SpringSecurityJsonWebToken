package com.vijay.springsecurityjwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vijay.springsecurityjwt.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	public User findByUsername(String username);
	

}
