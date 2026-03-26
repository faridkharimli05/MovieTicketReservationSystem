package com.example.movieticketreservation.repository;

import com.example.movieticketreservation.entity.Reservation;
import com.example.movieticketreservation.entity.User;
import com.example.movieticketreservation.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUserAndStatus(User user, ReservationStatus status);
    List<Reservation> findByStatusAndCreatedAtBefore(ReservationStatus status, LocalDateTime dateTime);


}
