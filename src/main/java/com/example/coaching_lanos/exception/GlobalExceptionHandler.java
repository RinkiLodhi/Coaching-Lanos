package com.example.coaching_lanos.exception;

import java.time.Instant;

import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ConfigDataResourceNotFoundException ex,HttpServletRequest req)
	{
		ErrorResponse body = new ErrorResponse(
			Instant.now().toString(),
			HttpStatus.NOT_FOUND.value(),
			"Reesourse which you are trying to find is not in the database",
			ex.getMessage(),
			req.getRequestURI());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
		
	}
	

}
