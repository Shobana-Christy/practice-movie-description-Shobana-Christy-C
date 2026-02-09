package com.example.movie_management.service;


import com.example.movie_management.exception.MovieManagementException;
import com.example.movie_management.model.Movie;
import com.example.movie_management.repository.MovieRepository;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpException;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Slf4j
@Service
public class MovieService {

//    private Log log = LoggerFactory.getLogger(MovieService.class);

    private Client client = new Client();

    private MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie add(Movie movie) throws MovieManagementException {
        try{
            GenerateContentResponse response = client.models
                    .generateContent("gemini-2.0-flash-001",
                            "Get description in 2000 characters for the movie " + movie.getTitle(),null);
            log.info("Response for the movie title with description "+response.text());
            movie.setDescription(response.text());
            return movieRepository.save(movie);
        } catch(IOException | HttpException exception){
            log.error("Error occured ", exception);
            throw new MovieManagementException("Error occurred during add movie");
        }
    }

    public List<Movie> viewall() {
            return movieRepository.findAll();
    }


}
