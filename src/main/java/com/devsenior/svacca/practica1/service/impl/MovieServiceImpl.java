package com.devsenior.svacca.practica1.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.svacca.practica1.exception.MovieAlreadyExistException;
import com.devsenior.svacca.practica1.exception.ResourceNotFoundException;
import com.devsenior.svacca.practica1.model.dto.MovieRequestDTO;
import com.devsenior.svacca.practica1.model.dto.MovieResponseDTO;
import com.devsenior.svacca.practica1.model.entity.Movie;
import com.devsenior.svacca.practica1.repository.MovieRepository;
import com.devsenior.svacca.practica1.service.MovieService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public MovieResponseDTO create(MovieRequestDTO request) {

        movieRepository.findByTitle(request.getTitle())
                .ifPresent(movie -> {
                    throw new MovieAlreadyExistException("La película ya existe");
                });
        var movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setDirector(request.getDirector());
        movie.setGenre(request.getGenre());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setImdbrating(request.getImdbrating());

        var create = movieRepository.save(movie);
        return new MovieResponseDTO(create);
    }

    @Override
    public MovieResponseDTO getMovieById(Long id) {
        var movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la película")); // excepcion luego de
                                                                                                 // declarar
        return new MovieResponseDTO(movie);
    }

    @Override
    public List<MovieResponseDTO> getAllMovies(String director, String genre) {
        var hasDirector = director != null && !director.isBlank();
        var hasGenre = genre != null && !genre.isBlank();

        if (hasDirector || hasDirector && hasGenre == true) {
            return movieRepository.findByDirectorContainingIgnoreCase(director)
                    .stream()
                    .map(MovieResponseDTO::new)
                    .toList();
        }

        if (hasGenre) {
            return movieRepository.findByGenreIgnoreCase(genre)
                    .stream()
                    .map(MovieResponseDTO::new)
                    .toList();
        }

        return movieRepository.findAll()
                .stream()
                .map(MovieResponseDTO::new)
                .toList();
    }

    @Override
    public MovieResponseDTO updateMovie(Long id, MovieRequestDTO request) {
        var movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("La película no existe"));
        // if (exist == null)
        // throw new ResourceNotFoundException("La película no existe");

        // var movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setDirector(request.getDirector());
        movie.setGenre(request.getGenre());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setImdbrating(request.getImdbrating());

        var update = movieRepository.save(movie);
        return new MovieResponseDTO(update);
    }

    @Override
    public void deleteMovie(Long id) {
        var exist = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("La película no existe"));
        // if (exist == null)
        // throw new ResourceNotFoundException("La película no existe");
        movieRepository.deleteById(exist.getId());
    }

}
