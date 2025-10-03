package com.example.e4springdatajpa.Helper;

import com.example.e4springdatajpa.DTO.MovieDTO;
import com.example.e4springdatajpa.Entity.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieHelper {
    public MovieDTO toDto(Movie movieEntity){
        MovieDTO dto = new MovieDTO();
        dto.setTitle(movieEntity.getTitle());
        dto.setDirector(movieEntity.getDirector());
        dto.setYear(movieEntity.getYear());
        dto.setGenre(movieEntity.getGenre());
        dto.setRating(movieEntity.getRating());
        return dto;
    }

    public Movie toEntity(MovieDTO movieDTO){
        Movie entity = new Movie();
        entity.setTitle(movieDTO.getTitle());
        entity.setDirector(movieDTO.getDirector());
        entity.setYear(movieDTO.getYear());
        entity.setGenre(movieDTO.getGenre());
        entity.setRating(movieDTO.getRating());
        return entity;
    }

    public Movie updateMovieRating(Movie movie, MovieDTO updatedMovie){
        movie.setRating(updatedMovie.getRating());
        return movie;
    }
}
