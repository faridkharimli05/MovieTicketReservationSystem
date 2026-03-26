package com.example.movieticketreservation.repository;

import com.example.movieticketreservation.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
