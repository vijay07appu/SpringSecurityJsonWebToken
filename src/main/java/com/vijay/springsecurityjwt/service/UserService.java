package com.vijay.springsecurityjwt.service;

import org.springframework.stereotype.Service;

import com.vijay.springsecurityjwt.dto.LoginRequestDTO;
import com.vijay.springsecurityjwt.dto.LoginResponseDTO;
import com.vijay.springsecurityjwt.dto.RegisterRequestDTO;
import com.vijay.springsecurityjwt.dto.RegisterResponseDTO;
import com.vijay.springsecurityjwt.entity.User;

@Service
public interface UserService {
	public RegisterResponseDTO register(RegisterRequestDTO registerRequestDTO);
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO);

}
