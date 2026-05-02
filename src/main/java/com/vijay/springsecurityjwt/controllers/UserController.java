package com.vijay.springsecurityjwt.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.springsecurityjwt.dto.LoginRequestDTO;
import com.vijay.springsecurityjwt.dto.LoginResponseDTO;
import com.vijay.springsecurityjwt.dto.RegisterRequestDTO;
import com.vijay.springsecurityjwt.dto.RegisterResponseDTO;
import com.vijay.springsecurityjwt.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class UserController {
	
	@Autowired
	UserService userService;
	
	
	
	@PostMapping("/public/users/register")
	public ResponseEntity<RegisterResponseDTO> registerController(@Valid @RequestBody RegisterRequestDTO registerRequestDTO){
		
		RegisterResponseDTO registerResponseDTO=userService.register(registerRequestDTO);
		return new ResponseEntity<RegisterResponseDTO>(registerResponseDTO,HttpStatus.CREATED);
		
		
	}
	
	@PostMapping("/public/users/login")
	public ResponseEntity<LoginResponseDTO> loginController(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
		LoginResponseDTO loginResponseDTO=userService.login(loginRequestDTO);
		return new ResponseEntity<LoginResponseDTO>(loginResponseDTO,HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/admin/getUser")
	public void getUser()
	{
		System.out.println("I am admin, JWT is working good");
	}
	

}
