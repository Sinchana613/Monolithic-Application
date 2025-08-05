package com.example.flightreservation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.flightreservation.entity.Reservation;
import com.example.flightreservation.service.ReservationService;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/flight/{flightId}")
    public ResponseEntity<Reservation> reserve(@PathVariable Long flightId,
                                               @RequestBody Reservation reservation) {
        return new ResponseEntity<>(reservationService.makeReservation(flightId, reservation), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/flight/{flightId}")
    public List<Reservation> getByFlight(@PathVariable Long flightId) {
        return reservationService.getReservationsForFlight(flightId);
    }

    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        reservationService.cancelReservation(id);
    }
}
