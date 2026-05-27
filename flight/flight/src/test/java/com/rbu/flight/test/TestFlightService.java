package com.rbu.flight.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.rbu.flight.entity.Flight;
import com.rbu.flight.repo.FlightRepo;
import com.rbu.flight.service.FlightService;

import static org.mockito.BDDMockito.*;

@Disabled
@SpringBootTest
@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestFlightService {

    @Mock
    private FlightRepo repo;

    @InjectMocks
    private FlightService service;

    private Flight flight, flight2;

    @BeforeEach
    public void setUp() {
        flight = new Flight(106, "Etihad", "Nagpur", "Pune", 4999);
        flight2 = new Flight(107, "Indigo", "Mumbai", "Delhi", 6500);
    }

    @Test
    @Order(1)
    public void testSaveFlight() {
        given(repo.save(flight)).willReturn(flight);
        Flight savedFlight = service.save(flight);
        assertNotNull(savedFlight);
    }

    @Test
    @Order(2)
    public void testFindByCode() {
        given(repo.findById(106)).willReturn(Optional.of(flight));
        Flight result = service.findByCode(106);
        assertNotNull(result);
    }

    @Test
    @Order(3)
    public void testFindAll() {
        given(repo.findAll()).willReturn(List.of(flight, flight2));
        List<Flight> flights = service.findAll();
        assertEquals(2, flights.size());
    }

    @Test
    @Order(4)
    public void testFindByCarrier() {
        given(repo.findByCarrier("Etihad")).willReturn(List.of(flight));
        List<Flight> flights = service.findByCarrier("Etihad");
        assertEquals(1, flights.size());
    }

    @Test
    @Order(5)
    public void testFindByRoute() {
        given(repo.findByRoute("Nagpur", "Pune")).willReturn(List.of(flight));
        List<Flight> flights = service.findByRoute("Nagpur", "Pune");
        assertEquals(1, flights.size());
    }

    @Test
    @Order(6)
    public void testFindByPriceRange() {
        given(repo.findByPriceRange(4000, 7000)).willReturn(List.of(flight, flight2));
        List<Flight> flights = service.findByPriceRange(4000, 7000);
        assertEquals(2, flights.size());
    }

    @Test
    @Order(7)
    public void testDelete() {
        willDoNothing().given(repo).deleteById(flight.getCode());
        service.delete(flight.getCode());
        verify(repo, times(1)).deleteById(flight.getCode());
    }
}

