package com.example.flightreservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.flightreservation.entity.Flight;
import com.example.flightreservation.repository.FlightRepository;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepo;

    public Flight addFlight(Flight flight) {
        if (flightRepo.findByFlightNumber(flight.getFlightNumber()).isPresent()) {
            throw new RuntimeException("Flight number already exists!");
        }
        return flightRepo.save(flight);
    }

    public List<Flight> getAllFlights() {
        return flightRepo.findAll();
    }

    public Flight getFlightById(Long id) {
        return flightRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
    }

    public Flight updateFlight(Long id, Flight updated) {
        Flight flight = getFlightById(id);
        flight.setOrigin(updated.getOrigin());
        flight.setDestination(updated.getDestination());
        flight.setDepartureTime(updated.getDepartureTime());
        flight.setSeatsAvailable(updated.getSeatsAvailable());
        return flightRepo.save(flight);
    }

    public void deleteFlight(Long id) {
        flightRepo.deleteById(id);
    }
}
