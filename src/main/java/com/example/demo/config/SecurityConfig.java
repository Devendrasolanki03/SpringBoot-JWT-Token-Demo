package com.example.demo.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

	
	
	@Autowired
	 private JwtAuthenticationFilter filter;

	    public SecurityConfig(JwtAuthenticationFilter filter) {
	        this.filter = filter;
	    }

	    @Bean
	    public SecurityFilterChain chain(HttpSecurity http) throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())
	            .sessionManagement(s ->
	                s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	            .authorizeHttpRequests(auth -> auth

	                // PUBLIC
	                .requestMatchers("/auth/**").permitAll()

	                // ADMIN ONLY
	                .requestMatchers("/admin/**").hasRole("ADMIN")

	                // USER ONLY
	                .requestMatchers("/user/**").hasAnyRole("USER","ADMIN")

	                // ANY OTHER REQUEST
	                .anyRequest().authenticated()
	            )
	            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	    }

	    @Bean
	    PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
}
