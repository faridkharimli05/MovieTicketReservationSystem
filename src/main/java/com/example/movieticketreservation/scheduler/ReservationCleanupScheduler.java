package com.example.movieticketreservation.scheduler;


import com.example.movieticketreservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ReservationCleanupScheduler {

    private final ReservationService reservationService;

    @Scheduled(fixedRate = 600_000)
    public void cleanupReservations(){
        reservationService.deleteExpiredReservations();
    }

}
