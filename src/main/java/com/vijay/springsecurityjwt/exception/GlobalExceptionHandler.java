package com.vijay.springsecurityjwt.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler  {
	
	@Autowired
	ErrorResponse errorResponse;
	
	// Validation error
	// These are handled at controllers level only
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidErrors(MethodArgumentNotValidException ex)
	{
		Map<String, String> errors= new HashMap<>();
		for(FieldError err:ex.getBindingResult().getFieldErrors()) {
			errors.put(err.getField(), err.getDefaultMessage());
			
		}
		errorResponse.setLocalDateTime(LocalDateTime.now());
		errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
		errorResponse.setError("Validation Failed Error");
		errorResponse.setMessage("Invalid Fields");
		errorResponse.setErrors(errors);

	    return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		
	}
	
	  // Duplication error From DB
	 // Because of uniqueContraints we can differentiate which is duplicate like username or email.
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateError(DuplicateResourceException ex)
	{
		errorResponse.setLocalDateTime(LocalDateTime.now());
		errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
		errorResponse.setError("Duplicate resource Error");
		errorResponse.setMessage(ex.getMessage());
		errorResponse.setErrors(null);
		
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}
	
	// InvalidCredentials error from db
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleInvalidCredentialsError(InvalidCredentialsException ex){
		errorResponse.setLocalDateTime(LocalDateTime.now());
		errorResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
		errorResponse.setError("Authentication failed error");
		errorResponse.setMessage(ex.getMessage());
		errorResponse.setErrors(null);
		
		return new ResponseEntity<>(errorResponse,HttpStatus.UNAUTHORIZED);
	}
	
	
	// handle generic exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenricError(Exception ex){
		errorResponse.setLocalDateTime(LocalDateTime.now());
		errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
		errorResponse.setError("Internal server error");
		errorResponse.setMessage(ex.getMessage());
		errorResponse.setErrors(null);
		
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}

}
