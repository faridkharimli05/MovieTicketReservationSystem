package com.example.movieticketreservation.exception;

import com.example.movieticketreservation.entity.Reservation;

public class ReservationException extends RuntimeException {
    public ReservationException(String message){
        super(message);
    }
}
