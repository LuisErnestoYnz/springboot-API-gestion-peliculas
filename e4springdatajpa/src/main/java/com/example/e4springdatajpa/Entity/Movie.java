package com.example.e4springdatajpa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "MOVIES")  // Nombre que tendrá la tabla en la BD (nombre en plural)
public class Movie {
    // llave primaria y estrategia
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // Permite que nuestro proveedor  de persistencia eliga la estrategia
    private int id;

    @Column(name = "TITLE", nullable = false)
    private String title;

    @Column(name = "DIRECTOR", nullable = false)
    private String director;

    @Column(name = "YEAR")
    private int year;

    @Column(name = "GENRE")
    private String genre;

    @Column(name = "RATING")
    private double rating;

    // Actualizará automáticamente cada que se inserte un registro en la BD
    @Column(name = "REGISTRY_DATE")
    @CreationTimestamp
    private LocalDateTime registryDate;
    // Actualizará automáticamente cada que se actualice un registro en la BD
    @Column(name = "UPDATE_DATE")
    @UpdateTimestamp
    private LocalDateTime updateDate;
}
