package com.example.course.resources.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.course.services.exceptions.DatabaseException;
import com.example.course.services.exceptions.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ResourceExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<StandardError> resourceNotFound(ResourceNotFoundException e,HttpServletRequest request){
		String error = "Resource not found";
		HttpStatus Status = HttpStatus.NOT_FOUND;
		StandardError err = new StandardError(Instant.now(), Status.value(), error, e.getMessage(), request.getRequestURI());
		return ResponseEntity.status(Status).body(err);
	}
	
	@ExceptionHandler(DatabaseException.class)
	public ResponseEntity<StandardError> database(DatabaseException e,HttpServletRequest request){
		String error = "Database error";
		HttpStatus Status = HttpStatus.BAD_REQUEST;
		StandardError err = new StandardError(Instant.now(), Status.value(), error, e.getMessage(), request.getRequestURI());
		return ResponseEntity.status(Status).body(err);
	}

}
