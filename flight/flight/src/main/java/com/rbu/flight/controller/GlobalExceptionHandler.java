package com.rbu.flight.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rbu.flight.exception.InvalidFlight;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(InvalidFlight.class)
	public ResponseEntity<String> handleInvalidFlight(InvalidFlight e){
	return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);

	}
}
