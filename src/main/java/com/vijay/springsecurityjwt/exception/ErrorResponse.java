package com.vijay.springsecurityjwt.exception;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
// Exclude fields that are null from the JSON response.
public class ErrorResponse {
	private LocalDateTime localDateTime;
	private int status;
	private String error;
	private String message;
	private Map<String, String>errors;
	// This is used to handle multiple errors at a time. Like errors at validation

}
