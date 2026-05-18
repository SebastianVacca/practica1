package com.devsenior.svacca.practica1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.svacca.practica1.model.dto.MovieRequestDTO;
import com.devsenior.svacca.practica1.model.dto.MovieResponseDTO;
import com.devsenior.svacca.practica1.service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    public ResponseEntity<MovieResponseDTO> createMovie(@Valid @RequestBody MovieRequestDTO request) {
        var response = movieService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body((response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> getMovieById(@Valid @PathVariable Long id) {
        var response = movieService.getMovieById(id);
        return ResponseEntity.ok((response));
    }

    @GetMapping
    public ResponseEntity<List<MovieResponseDTO>> getAllMovies(@RequestParam(required = false) String director,
            @RequestParam(required = false) String genre) {
        var response = movieService.getAllMovies(director, genre);
        return ResponseEntity.ok((response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> updateMovie(@PathVariable Long id, @Valid @RequestBody MovieRequestDTO request) {
        var response = movieService.updateMovie(id, request);
        return ResponseEntity.ok((response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
}
