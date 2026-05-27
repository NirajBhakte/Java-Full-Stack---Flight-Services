package com.rbu.flight.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rbu.flight.entity.Flight;
import com.rbu.flight.repo.FlightRepo;

@Service
public class FlightServiceImpl implements FlightService{
	
	@Autowired
	private FlightRepo repo;

	@Override
	public Flight save(Flight flight) {
		return repo.save(flight);
	}

	@Override
	public Flight findByCode(int code) {
		return repo.findByCode(code);
	}

	@Override
	public List<Flight> findByCarrier(String carrier) {
		return repo.findByCarrier(carrier);
	}

	@Override
	public List<Flight> findByRoute(String carrier, String destination) {
		return repo.findByRoute(carrier, destination);
	}

	@Override
	public List<Flight> findByPriceRange(double min, double max) {
	
		return repo.findByPriceRange(min, max);
	}

	@Override
	public List<Flight> findAll() {
		return repo.findAll();
	}

	@Override
	public boolean delete(int code) {
		Flight f = repo.findByCode(code);
	
		if(f == null) {
			return false;
		}
		repo.delete(f);
		return true;
	}

}
