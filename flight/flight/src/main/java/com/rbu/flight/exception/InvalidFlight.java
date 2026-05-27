package com.rbu.flight.exception;

public class InvalidFlight extends RuntimeException{
	
	public InvalidFlight() {
	}
	
	public InvalidFlight(String msg) {
		super(msg);
	}
	

}
