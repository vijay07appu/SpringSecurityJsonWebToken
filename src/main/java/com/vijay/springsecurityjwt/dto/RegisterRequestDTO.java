package com.vijay.springsecurityjwt.dto;

import org.springframework.stereotype.Component;

import com.vijay.springsecurityjwt.entity.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



/*
 * 
DTO = Data Transfer Object
It’s a class used to transfer data between client (Postman/UI) and server

Why do we need DTO?
You could use your @Entity directly… but that’s a bad idea.

❌ Problem if you use Entity directly:
Exposes sensitive data (like password, internal fields)
Tight coupling between DB and API
Hard to control input/output

DTO is like a form you fill 📝
Entity is like database record 📦

Client (JSON) → DTO → Service → Entity → Database

*/

// DTO should never be bean, they should be build manually using builders

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder    
// @Builder (from Project Lombok) lets you create objects in a clear, step-by-step way without using complex constructors.
public class RegisterRequestDTO {
	
	// @NotBlank is a validation annotation 
	@NotBlank(message = "username is required")
	@Size(min=5,max=25,message="username must between 5 t0 20 characters")
	private String username;
	
	@NotBlank(message = "password is required")
	@Size(min=6,message="Password should be atleast 6 characters")
	private String password;
	
	@NotNull(message = "Role is required")
	private Role role;
	
	

}

/*
What is Validation?

Validation = checking user input before processing

👉 Ensures:

Required fields are present
Data is correct
Prevents bad data in DB

Enable validation in Controller
@PostMapping("/register")
public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
    // logic
}

👉 @Valid triggers validation automatically  */
