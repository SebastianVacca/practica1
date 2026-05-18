package com.devsenior.svacca.practica1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.svacca.practica1.model.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByDirectorContainingIgnoreCase(String director);
    List<Movie> findByGenreIgnoreCase(String genre);
    Optional<Movie> findByTitle(String title);
}
