package com.vijay.springsecurityjwt.dto;


import org.springframework.stereotype.Component;

import com.vijay.springsecurityjwt.entity.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponseDTO {
	private Long id;
	private String username;
	private Role role;
	

}
