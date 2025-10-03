package com.example.e4springdatajpa.Repository;

import com.example.e4springdatajpa.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    // encontrar por genero ignorando mayus/minus y por año mayor o igual que
    List<Movie> findByGenreIgnoreCaseAndYearGreaterThanEqual(String genre, int year);

    // encontrar movie por titulo
    Optional<Movie> findByTitle(String title);

    // elimina por director ignorando mayusculas y minusculas
    void deleteByDirectorIgnoreCase(String director);

    // ordena rating de manera descendente y muestra los primeros 5 registros
    List<Movie> findTop5ByOrderByRatingDesc();
}
