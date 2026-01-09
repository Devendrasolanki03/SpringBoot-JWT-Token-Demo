package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthRequestDTO;
import com.example.demo.dto.AuthResponseDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.UserAlreadyExistException;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	 private  UserRepository repo;
	@Autowired
	    private PasswordEncoder encoder;
	@Autowired
	    private  AuthenticationManager authManager;
	@Autowired
	    private final JwtService jwtService;

	    public AuthController(UserRepository repo,
	                          PasswordEncoder encoder,
	                          AuthenticationManager authManager,
	                          JwtService jwtService) {
	        this.repo = repo;
	        this.encoder = encoder;
	        this.authManager = authManager;
	        this.jwtService = jwtService;
	    }

	    @PostMapping("/register")
	    public String register(@RequestBody AuthRequestDTO request) {

	        if (repo.findByUsername(request.getUsername()).isPresent())
	            throw new UserAlreadyExistException("Username already exists");

	        User user = new User();
	        user.setUsername(request.getUsername());
	        user.setPassword(encoder.encode(request.getPassword()));
	        user.setRole("USER");

	        repo.save(user);

	        return "User registered successfully";
	    }
	    @PostMapping("/login")
	    public AuthResponseDTO login(@RequestBody AuthRequestDTO request) {

	        try {
	            authManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                    request.getUsername(),
	                    request.getPassword()
	                )
	            );
	        } catch (AuthenticationException e) {
	            throw new InvalidCredentialsException("Invalid credentials");
	        }

	        String token = jwtService.generateToken(request.getUsername());
	        return new AuthResponseDTO(token);
	    }

}

