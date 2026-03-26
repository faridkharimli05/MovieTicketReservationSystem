package com.example.movieticketreservation.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String genre;

    private int totalSeats;

    private int availableSeats;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "movie")
    private List<Reservation> reservations;
}