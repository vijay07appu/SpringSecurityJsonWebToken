package com.vijay.springsecurityjwt.mapper;

import com.vijay.springsecurityjwt.dto.RegisterRequestDTO;
import org.springframework.stereotype.Component;


import com.vijay.springsecurityjwt.dto.RegisterResponseDTO;
import com.vijay.springsecurityjwt.entity.Role;
import com.vijay.springsecurityjwt.entity.User;

// this class provide the methods to convert Dto -> Entity and Entity ->Dto

@Component
public class Mapper {
	
	

	public RegisterResponseDTO toDto(User user) {
		if(user==null) {
			return null;
		}
		return RegisterResponseDTO.builder()
				.id(user.getId())
				.username(user.getUsername())
				.role(user.getRole())
				.build();
				
				
	}
	
	public User toEntity(RegisterRequestDTO registerRequestDTO) {
		if(registerRequestDTO==null)
		{
			return null;
			
		}
		return User.builder()
				.username(registerRequestDTO.getUsername())
				.password(registerRequestDTO.getPassword())
				.role(registerRequestDTO.getRole())
				.build();
	}

}
