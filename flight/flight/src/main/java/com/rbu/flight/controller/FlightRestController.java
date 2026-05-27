package com.rbu.flight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rbu.flight.entity.Flight;
import com.rbu.flight.service.FlightService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("api/v1/flights")
public class FlightRestController {
	
	@Autowired
	private FlightService service;
	
	@PostMapping()
	public ResponseEntity<Flight> save(@RequestBody Flight flight) {
		Flight resp = service.save(flight);
		return new ResponseEntity<Flight>(resp, HttpStatus.OK);
	}
	
	@GetMapping(value = "/code/{code}")
	public ResponseEntity<Flight> findByCode(@PathVariable int code){
		Flight resp = service.findByCode(code);
		return new ResponseEntity<Flight>(resp, HttpStatus.FOUND);
	}
	
	@GetMapping("/carrier/{carrier}")
	public ResponseEntity<List<Flight>> findByCarrier(@PathVariable String carrier){
		List<Flight> resp = service.findByCarrier(carrier);
		return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
	}
	
	@GetMapping("/route")
	public ResponseEntity<List<Flight>> findByRoute(@RequestParam String source, @RequestParam String destination){
		List<Flight> resp = service.findByRoute(source, destination);
		return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
	}
	
	@GetMapping("/price")
	public ResponseEntity<List<Flight>> findByPriceRange(@RequestParam int min, @RequestParam int max){
		List<Flight> resp = service.findByPriceRange(min, max);
		return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
	}
	
	@GetMapping
	public ResponseEntity<List<Flight>> findAll(){
		List<Flight> resp = service.findAll();
		return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
	}
	
	@DeleteMapping("/{code}")
	public ResponseEntity<Boolean> delete(@PathVariable int code){
		if(service.delete(code)) {
			return new ResponseEntity<Boolean>(HttpStatus.OK);
		}
		else {
			return new ResponseEntity<Boolean>(HttpStatus.NOT_FOUND);

		}
		
	}
}
