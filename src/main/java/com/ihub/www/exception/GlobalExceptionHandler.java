package com.ihub.www.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> globalException(ResourceNotFoundException ex)
	{
		String message=ex.getMessage();
		//return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
		//return ResponseEntity.notFound().build();
		return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
	}
}
