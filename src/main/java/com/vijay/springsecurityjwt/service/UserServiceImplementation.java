package com.vijay.springsecurityjwt.service;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.vijay.springsecurityjwt.Security.JWTUtil;
import com.vijay.springsecurityjwt.dto.LoginRequestDTO;
import com.vijay.springsecurityjwt.dto.LoginResponseDTO;
import com.vijay.springsecurityjwt.dto.RegisterRequestDTO;
import com.vijay.springsecurityjwt.dto.RegisterResponseDTO;
import com.vijay.springsecurityjwt.entity.User;
import com.vijay.springsecurityjwt.exception.DuplicateResourceException;
import com.vijay.springsecurityjwt.exception.InvalidCredentialsException;
import com.vijay.springsecurityjwt.mapper.Mapper;
import com.vijay.springsecurityjwt.repository.UserRepository;

import io.jsonwebtoken.Jwts;



@Component
public class UserServiceImplementation implements UserService {
	
	private final PasswordEncoder passwordEncoder;

	@Autowired
	Mapper mapper;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	JWTUtil jwtUtil;
	
	@Autowired
	AuthenticationManager authenticationManager;


	UserServiceImplementation(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}
	
	
	public RegisterResponseDTO register(RegisterRequestDTO registerRequestDTO) {
		try {
		User user=mapper.toEntity(registerRequestDTO);
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		User savedUserEntity=userRepository.save(user);
		return mapper.toDto(savedUserEntity);
		}catch(DataIntegrityViolationException ex) {
			
			Throwable root=NestedExceptionUtils.getRootCause(ex);
			if(root instanceof ConstraintViolationException constraintViolationException)
			{
				 String constraintName=constraintViolationException.getConstraintName();

	                if("uk_username".equals(constraintName))
	                {
	                    throw new DuplicateResourceException("userName already Exists");
	                }
			}
			throw new DuplicateResourceException("Duplicate value found");
		}
		
	}
	
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
		
		 User userDb=userRepository.findByUsername(loginRequestDTO.getUsername());
		 if(userDb==null)
         {
             throw new InvalidCredentialsException("Invalid user name ");

         }
		 // this is doing manually
	//	 boolean isPasswordValid=passwordEncoder.matches(loginRequestDTO.getPassword(),userDb.getPassword());
	/*	 if(!isPasswordValid){
             throw new InvalidCredentialsException("Invalid password ");
         }     */
		 // use Authentication manager to avoid manually
		 
		// 🔥 Spring handles authentication
	        var authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                		loginRequestDTO.getUsername(),
	                		loginRequestDTO.getPassword()
	                )
	        );
	        
	     // get authenticated user
	        UserDetails user = (UserDetails) authentication.getPrincipal();

	        String token = jwtUtil.generateToken(user.getUsername());
		 
         return LoginResponseDTO.builder()
        		 .token(token)
        		 .username(userDb.getUsername())
        		 .role(userDb.getRole().name())
        		 .build();
	}

}
