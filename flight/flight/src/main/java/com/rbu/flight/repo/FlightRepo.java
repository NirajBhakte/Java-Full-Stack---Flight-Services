package com.rbu.flight.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rbu.flight.entity.Flight;

public interface FlightRepo extends JpaRepository<Flight, Integer>{
	
	public Flight findByCode(int code);
	
	public List<Flight> findByCarrier(String carrier);
	
	@Query("FROM Flight WHERE source = :source AND destination = :destination")
	public List<Flight> findByRoute(@Param("source") String source,
	                                @Param("destination") String destination);
	
	@Query("FROM Flight WHERE cost BETWEEN :min AND :max")
	public List<Flight> findByPriceRange(@Param("min") double min,
	                                     @Param("max") double max);

	
}
