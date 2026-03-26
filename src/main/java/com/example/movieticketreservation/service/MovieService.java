package com.example.movieticketreservation.service;

import com.example.movieticketreservation.entity.Movie;
import com.example.movieticketreservation.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public Movie createMovie(String title, String genre, int totalSeats) {
        Movie movie = Movie.builder()
                .title(title)
                .genre(genre)
                .totalSeats(totalSeats)
                .availableSeats(totalSeats)
                .createdAt(LocalDateTime.now())
                .build();
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
}


