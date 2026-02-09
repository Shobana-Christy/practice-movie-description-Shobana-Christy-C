package com.example.movie_management.controller;

import com.example.movie_management.exception.MovieManagementException;
import com.example.movie_management.model.Movie;
import com.example.movie_management.repository.MovieRepository;
import com.example.movie_management.service.MovieService;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/movies")
public class MovieController {

    private MovieService movieService;
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> viewAllMovies(){
        return movieService.viewall();
    }


    @PostMapping
    public Movie addMovies(@RequestBody Movie movie) throws MovieManagementException {
        return movieService.add(movie);
    }


}
