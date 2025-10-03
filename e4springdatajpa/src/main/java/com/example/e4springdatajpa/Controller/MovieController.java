package com.example.e4springdatajpa.Controller;

import com.example.e4springdatajpa.Bean.ResponseBean;
import com.example.e4springdatajpa.DTO.MovieDTO;
import com.example.e4springdatajpa.Entity.Movie;
import com.example.e4springdatajpa.Service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    // Devolver todos los registros que hay en la Tabla Movies de la BD
    @GetMapping
    public List<MovieDTO> getAllMovies() {
        return movieService.getAllMovies();
    }

    // Guardar una lista de entities (Movie) en una sola operación en la bd
    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseBean saveBooks (@RequestBody List<MovieDTO> entities) {
        return movieService.saveMovies(entities);
    }

    // Filtrar búsqueda con respecto al genre de la Movie y rating
    @GetMapping("/filter")
    public List<MovieDTO> getMoviesByGenreAndYear(@RequestParam String genre, @RequestParam int year) {
        return movieService.findByGenreAndYear(genre, year);
    }

    // Actualizar la calificación de una película en específico
    @PutMapping("/rating/{title}")
    public Movie updateMovieRating(@RequestParam String title, @RequestBody MovieDTO movieUpdated) {
        return movieService.updateMovieRating(title, movieUpdated);
    }

    // Eliminar todas las películas de un director en específico
    @DeleteMapping("/director/{director}")
    public void deleteMoviesByDirector(@PathVariable String director) {
        movieService.deleteByDirector(director);
    }

    // Devolver el Top 5 de las películas con mayor calificación
    @GetMapping("/top-rated")
    public List<MovieDTO> getTop5MoviesByRating() {
        return movieService.getTop5RatedMovies();
    }

}
