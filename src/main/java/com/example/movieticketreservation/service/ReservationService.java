package com.example.movieticketreservation.service;

import com.example.movieticketreservation.entity.Movie;
import com.example.movieticketreservation.entity.Reservation;
import com.example.movieticketreservation.entity.User;
import com.example.movieticketreservation.enums.ReservationStatus;
import com.example.movieticketreservation.exception.ReservationException;
import com.example.movieticketreservation.repository.MovieRepository;
import com.example.movieticketreservation.repository.ReservationRepository;
import com.example.movieticketreservation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public Reservation createReservation(Long userId, Long movieId) {
        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new ReservationException("User not found"));

            Movie movie = movieRepository.findById(movieId)
                    .orElseThrow(() -> new ReservationException("Movie not found"));

            if (!user.isActive()) {
                throw new ReservationException("User is not active");
            }

            if (movie.getAvailableSeats() <= 0) {
                throw new ReservationException("No available seats");
            }

            movie.setAvailableSeats(movie.getAvailableSeats() - 1);
            movieRepository.save(movie);

            Reservation reservation = new Reservation();
            reservation.setUser(user);
            reservation.setMovie(movie);
            reservation.setStatus(ReservationStatus.PENDING);

            return reservationRepository.save(reservation);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public Reservation approveReservation(Long reservationId, Long adminId) {
        User admin = userRepository.findById(adminId).orElseThrow();
        if (admin.getRole() != User.Role.ADMIN) throw new RuntimeException("Only admin can approve");

        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow();
        if (reservation.getStatus() != ReservationStatus.PENDING) throw new RuntimeException("Reservation not pending");

        Movie movie = reservation.getMovie();
        if (movie.getAvailableSeats() <= 0) throw new RuntimeException("No available seats");

        reservation.setStatus(ReservationStatus.APPROVED);
        reservation.setApprovedAt(LocalDateTime.now());
        movie.setAvailableSeats(movie.getAvailableSeats() - 1);

        movieRepository.save(movie);
        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public void deleteExpiredReservations() {
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
        List<Reservation> reservations = reservationRepository.findAll();
        ChronoLocalDateTime<?> expirationTime = null;
        reservations.stream()
                .filter(res -> res.getCreatedAt() != null && res.getCreatedAt().isBefore(null))
                .forEach(reservationRepository::delete);
    }


    //add pr
}