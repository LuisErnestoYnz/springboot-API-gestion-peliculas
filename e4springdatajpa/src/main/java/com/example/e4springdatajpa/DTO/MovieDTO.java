package com.example.e4springdatajpa.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieDTO {
    // Se descarta mostrar los atributos de movie: registryDate y updateDate
    private String title;

    private String director;

    private int year;

    private String genre;

    private double rating;
}
