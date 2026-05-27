package com.rbu.flight.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rbu.flight.entity.Flight;

@Service
public interface FlightService {
	
	public Flight save(Flight flight);
	
	public Flight findByCode(int code);
	
	public List<Flight> findByCarrier(String carrier);
	
	public List<Flight> findByRoute(String carrier, String destination);
	
	public List<Flight> findByPriceRange(double min, double max);
	
	public List<Flight> findAll();
	
	public boolean delete(int code);

}
