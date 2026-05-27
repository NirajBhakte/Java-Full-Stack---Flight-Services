package com.rbu.flight.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.rbu.flight.entity.Flight;
import com.rbu.flight.repo.FlightRepo;

@DataJpaTest
@Disabled
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestFlightRepository {

    @Autowired
    private FlightRepo repo;

    @Test
    @DisplayName("Test 1: Save Flight Test")
    @Order(1)
    public void testSave() {
        Flight flight = new Flight(106, "Etihad", "Nagpur", "Pune", 4999);

        Flight savedEntity = repo.save(flight);
        assertNotNull(savedEntity);
    }

    @Test
    @Order(2)
    public void testFindById() {
        Flight flight = repo.findById(106).get();

        assertNotNull(flight);
    }

    @Test
    @Order(3)
    public void testFindAll() {
        List<Flight> flights = repo.findAll();
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(4)
    public void testFindByCode() {
        Flight flight = repo.findByCode(106);

        assertNotNull(flight);
    }

    @Test
    @Order(5)
    public void testFindByCarrier() {
        List<Flight> flights = repo.findByCarrier("Etihad");
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(6)
    public void testFindByRoute() {
        List<Flight> flights = repo.findByRoute("Nagpur", "Pune");
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(7)
    public void testFindByPriceRange() {
        List<Flight> flights = repo.findByPriceRange(4000, 6000);
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(8)
    public void testDelete() {
        repo.deleteById(106);
        Optional<Flight> flight = repo.findById(106);
        assertTrue(flight.isEmpty());
    }
}
