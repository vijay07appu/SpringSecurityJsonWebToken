package com.vijay.springsecurityjwt.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity  // this is to tell springboot "this class represent table in db"
  // this is change table name in db or default name is class name itself
@Table(
		name="users_table",
		uniqueConstraints = {
				@UniqueConstraint(name="uk_username",columnNames="username")
		})
//@Table(uniqueConstraints = ...) is used to define database-level unique constraints on one or more columns,
//ensuring data integrity and allowing better control and naming of constraints.
@NoArgsConstructor   // this create no argument constructor using lombok
@AllArgsConstructor
@Getter    // you can use getter or setter
@Setter
@Builder

//@Builder (from Project Lombok) lets you create objects in a clear, step-by-step way without using complex constructors.

// Don't use @Data because it has toString() => it could expose username and password;
/* @Override
public String toString() {
    return "User(username=" + username + ", password=" + password + ")";
}
sout(user) */
public class User{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,unique = true)  // this checks are validated in  db, when you try to insert user into table.
	private String username;
	@Column(nullable = false,unique = true)
	private String password;
	
	@Enumerated(EnumType.STRING)  // telling store Role as String in Db.
	@Column(nullable = false)
	private Role role;
}

// these errors will be checked at repository level , if error, it comes to service layer. Where it is caught and send
// to controller layer. This error is handled at controller layer.
/*👉 Database throws:

ConstraintViolationException
DataIntegrityViolationException */