package com.devsenior.svacca.practica1.model.dto;

import com.devsenior.svacca.practica1.model.entity.Movie;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MovieResponseDTO {
    private Long id;
    
    private String title;

    private String director;

    private String genre;

    @JsonProperty("year_released")
    private Integer releaseYear;

    @JsonProperty("imdb_score")
    private Double imdbrating;

    public MovieResponseDTO(Movie movie) {
        this.id = movie.getId();
        this.title = movie.getTitle();
        this.director = movie.getDirector();
        this.genre = movie.getGenre();
        this.releaseYear = movie.getReleaseYear();
        this.imdbrating = movie.getImdbrating();
    }
}
