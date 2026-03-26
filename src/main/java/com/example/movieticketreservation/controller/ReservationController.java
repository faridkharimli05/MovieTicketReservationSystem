package com.example.movieticketreservation.controller;


import com.example.movieticketreservation.entity.Reservation;
import com.example.movieticketreservation.service.ReservationService;
import com.example.movieticketreservation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final UserService userService;

    @PostMapping
    public Reservation createReservation(@RequestParam Long userId, @RequestParam Long movieId){
        return reservationService.createReservation(userId, movieId);
    }

    @PostMapping("/approve")
    public Reservation approveReservation(@RequestParam Long reservationId,
                                          @RequestParam Long adminId) {
        return reservationService.approveReservation(reservationId, adminId);
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }



}