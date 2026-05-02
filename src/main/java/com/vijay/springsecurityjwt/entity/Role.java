package com.vijay.springsecurityjwt.entity;

/* 
 * enum exists to restrict values and prevent bugs.
 * "role": "ADMIN" "role": "admin" "role": "AdMiN" "role": "SUPERUSER"   // invalid but still accepted
❌ No compile-time checking
❌ You must manually validate every time
❌ Easy to introduce bugs in authorization logic
 */

/*
 * If we user Enum :
 * Benefits:
✔ Only predefined values allowed
✔ Compile-time safety
✔ Automatic validation by Spring
✔ Cleaner, professional code
✔ Prevents security bugs */
public enum Role {
	USER, ADMIN

}
