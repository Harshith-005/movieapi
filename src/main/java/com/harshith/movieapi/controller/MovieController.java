package com.harshith.movieapi.controller;

import com.harshith.movieapi.MovieApiApplication;
import com.harshith.movieapi.dto.MovieDto;
import com.harshith.movieapi.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@Tag(name = "Movie API", description = "API for managing movies")
@AllArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @Operation(summary = "Create a new movie", description = "Adds a new movie to the database")
    @PostMapping
    @Parameter(description = "Movie details to be created", required = true)
    public MovieDto createMovie(@RequestBody MovieDto movieDto)
    {
       return movieService.createMovie(movieDto);
    }

    @Operation(summary = "Get all movies", description = "Retrieves a list of all movies in the database")
    @GetMapping("/all")
    public List<MovieDto> getAllMovies()
    {
        return movieService.getAllMovies();
    }

    @GetMapping
    public Page<MovieDto> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return movieService.getAllMovies(page, size);
    }

    @Operation(summary = "Get movie by ID", description = "Retrieves a movie by its unique ID")
    @GetMapping("/{id}")
    @Parameter(description = "ID of the movie to retrieve", required = true)
    public MovieDto getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }
    @Operation(summary = "Update a movie", description = "Updates the details of an existing movie by its ID")
    @PutMapping("/{id}")
    @Parameter(description = "ID of the movie to retrieve", required = true)
    public MovieDto updateMovie(@PathVariable Long id,@RequestBody MovieDto movieDto)
    {
        return movieService.updateMovie(id,movieDto);
    }

    @Operation(summary = "Delete a movie", description = "Deletes a movie from the database by its ID")
    @DeleteMapping("/{id}")
    @Parameter(description = "ID of the movie to retrieve", required = true)
    public void deleteMovie(@PathVariable Long id)
    {
        movieService.deleteMovie(id);
    }
    @Operation(summary = "Search movies by title", description = "Searches for movies that contain the specified title")
    @GetMapping("/search/title/{title}")
    @Parameter(description = "Title to search for in movie titles", required = true)
    public List<MovieDto> getMovieByTitle(@PathVariable String title) {
        return movieService.searchMovieByTitle(title);
    }

    @Parameter(description = "Genre to search for in movie genres", required = true)
    @Operation(summary = "Search movies by genre", description = "Searches for movies that belong to the specified genre")
    @GetMapping("/search/genre/{genre}")
    public List<MovieDto> getMovieByGenre(@PathVariable String genre) {
        return movieService.getMovieByGenre(genre);
    }

    @Parameter(description = "Release year to search for in movie release years", required = true)
    @Operation(summary = "Search movies by release year", description = "Searches for movies that were released in the specified year")
    @GetMapping("/search/year/{year}")
    public List<MovieDto> getMovieByYear(@PathVariable String year) {
        return movieService.getMovieByYear(year);
    }


}
