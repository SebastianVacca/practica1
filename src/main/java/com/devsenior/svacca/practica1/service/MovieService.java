package com.devsenior.svacca.practica1.service;

import java.util.List;

import com.devsenior.svacca.practica1.model.dto.MovieRequestDTO;
import com.devsenior.svacca.practica1.model.dto.MovieResponseDTO;

public interface MovieService {
    MovieResponseDTO create(MovieRequestDTO request);
    MovieResponseDTO getMovieById(Long id);
    List<MovieResponseDTO> getAllMovies(String director, String genre);
    MovieResponseDTO updateMovie(Long id, MovieRequestDTO request);
    void deleteMovie(Long id);
}
