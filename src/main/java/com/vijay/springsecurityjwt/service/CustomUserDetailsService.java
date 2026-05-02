package com.vijay.springsecurityjwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vijay.springsecurityjwt.entity.User;
import com.vijay.springsecurityjwt.exception.InvalidCredentialsException;
import com.vijay.springsecurityjwt.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	@Autowired
	UserRepository userRepository;
    
	@Override
    public UserDetails loadUserByUsername(String username){

		try{
            User userDB=userRepository.findByUsername(username);
            return org.springframework.security.core.userdetails.User
                    .builder()
                    .username(userDB.getUsername())
                    .password(userDB.getPassword())
                    .authorities(userDB.getRole().name())
                    .build();

        }catch(Exception e){
            throw new InvalidCredentialsException("Username not found, Try different one");
        }
    }

}
