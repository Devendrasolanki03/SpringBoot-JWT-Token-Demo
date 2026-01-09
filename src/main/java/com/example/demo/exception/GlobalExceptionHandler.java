package com.example.demo.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	
	 @ExceptionHandler(UserAlreadyExistException.class)
	    public ResponseEntity<Map<String, String>> handleUserExists(
	    		UserAlreadyExistException ex) {

	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(Map.of("error", ex.getMessage()));
	    }

	 @ExceptionHandler(InvalidCredentialsException.class)
	    public ResponseEntity<Map<String,String>> handleInvalidCred(
	            InvalidCredentialsException ex) {
	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .body(Map.of("error", ex.getMessage()));
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {

	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(Map.of("error", ex.getMessage()));
	    }
}
