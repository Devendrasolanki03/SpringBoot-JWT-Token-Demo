package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	  private UserRepository repo;

	    public CustomUserDetailsService(UserRepository repo) {
	        this.repo = repo;
	    }

	    @Override
	    public UserDetails loadUserByUsername(String username)
	            throws UsernameNotFoundException {

	        var user = repo.findByUsername(username)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

	        System.out.println("Loaded user: " + user.getUsername() + " with role: " + user.getRole());
	        return org.springframework.security.core.userdetails.User
	                .withUsername(user.getUsername())
	                .password(user.getPassword())
	                .roles(user.getRole())
	                .build();
	    }
}
