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
import org.springframework.stereotype.Service;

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



@Service
public class UserServiceImplementation implements UserService {
	
	

	@Autowired
	Mapper mapper;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	JWTUtil jwtUtil;
	
	@Autowired
	AuthenticationManager authenticationManager;


	@Autowired
	PasswordEncoder passwordEncoder;
	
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
		 
		 //   authenticationManager.authenticate this is the main entry point for authentication, it calls bean authenticationManager present in securityconfig.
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
	
	/* Step 1:  Create Authentication Request Object
	            new UsernamePasswordAuthenticationToken(username, password)

	           👉 This object contains:

	            username (principal)
	            password (credentials)
	           ❌ NOT authenticated yet  
	           
	   Step 2:   Call AuthenticationManager
                 authenticationManager.authenticate(...)

                 👉 This triggers Spring Security’s authentication process
	           
	            
	  Step 3:   AuthenticationManager → AuthenticationProvider

              Internally, Spring uses:
             👉 AuthenticationManager → delegates to → AuthenticationProvider

              Most commonly:
              ✅ DaoAuthenticationProvider
              
      Step 4:    Load User from DB
                 The provider calls:
                 userDetailsService.loadUserByUsername(username)
                 👉 Your implementation fetches:

                  username
                  hashed password
                  roles
                  
      Step 5️:     Password Verification 🔐 (MOST IMPORTANT)

                  Spring now compares passwords using your configured encoder:

                  passwordEncoder.matches(rawPassword, storedEncodedPassword)

                 👉 Example:

                 Type	                 Value
                 Input password	         1234
                 Stored password	     $2a$10$abc... (BCrypt hash)

                 👉 Internally:

                 matches("1234", "$2a$10$abc...")

                 ✔️ If match → success
                 ❌ If not → throws exception

     Step 6️:     If Authentication SUCCESS ✅

                 Spring returns a fully authenticated object:

                  UsernamePasswordAuthenticationToken

                 Now it contains:

                  userDetails
                  authorities (roles)
                  authenticated = true
                  
     Step 7:    If Authentication FAIL ❌

                Spring throws exception like:

                BadCredentialsException
               UsernameNotFoundException
    Step 8:            
               🔁 Final Result
                var authentication = ...

                👉 This object now represents:
 
                ✔️ Authenticated user
                ✔️ Contains roles
                ✔️ Ready for JWT generation
	            */
	

}
