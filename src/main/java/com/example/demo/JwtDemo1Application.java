package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.annotation.PostConstruct;
@SpringBootApplication
public class JwtDemo1Application {
//	@Autowired
//    private PasswordEncoder encoder;
	public static void main(String[] args) {
		SpringApplication.run(JwtDemo1Application.class, args);
		System.out.println("this is git testing");
	}

	
	// i have used this for password generation for admin...remember in every machiine different code is generated
//	@PostConstruct
//	public void generatePassword() {
//	    System.out.println("ENCODED = " + encoder.encode("dev123"));
//	}
//	
	
	
	
}
