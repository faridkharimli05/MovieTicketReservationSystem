package com.example.movieticketreservation.controller;


import com.example.movieticketreservation.entity.Movie;
import com.example.movieticketreservation.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    public Movie createMovie(@RequestParam String title, @RequestParam String genre, @RequestParam int totalSeats) {
        return movieService.createMovie(title, genre, totalSeats);
    }

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
}
