package com.example.e4springdatajpa.Service;

import com.example.e4springdatajpa.Bean.ResponseBean;
import com.example.e4springdatajpa.DTO.MovieDTO;
import com.example.e4springdatajpa.Entity.Movie;
import com.example.e4springdatajpa.Helper.MovieHelper;
import com.example.e4springdatajpa.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private MovieHelper movieHelper;

    public List<MovieDTO> getAllMovies() {
        List<Movie> moviesList = movieRepository.findAll();
        List<MovieDTO> moviesDTO = moviesList.stream().map(movie -> movieHelper.toDto(movie)).collect(Collectors.toList());
        return moviesDTO;
    }

    public ResponseBean saveMovies(List<MovieDTO> movies) {
        List<Movie> moviesList = movies.stream().map(movie -> movieHelper.toEntity(movie)).collect(Collectors.toList());
        movieRepository.saveAll(moviesList);
        ResponseBean responseBean = new ResponseBean("Success");
        return responseBean;
    }

    public List<MovieDTO> findByGenreAndYear(String genre, int year){
        List<Movie> moviesList = movieRepository.findByGenreIgnoreCaseAndYearGreaterThanEqual(genre, year);
        List<MovieDTO> moviesDTO = moviesList.stream().map(movie -> movieHelper.toDto(movie)).collect(Collectors.toList());
        return moviesDTO;
    }

    public Movie updateMovieRating(String title, MovieDTO updatedMovie){
        Optional<Movie> movie = movieRepository.findByTitle(title);
        if (movie.isPresent()) {
            return movieRepository.save(movieHelper.updateMovieRating(movie.get(), updatedMovie));
        }
        return null;
    }

    public void deleteByDirector(String director) {
        movieRepository.deleteByDirectorIgnoreCase(director);
    }

    public List<MovieDTO> getTop5RatedMovies() {
        List<Movie> topMovies = movieRepository.findTop5ByOrderByRatingDesc();
        return topMovies.stream().map(movie -> movieHelper.toDto(movie)).collect(Collectors.toList());
    }

}
