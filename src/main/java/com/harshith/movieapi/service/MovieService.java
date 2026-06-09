package com.harshith.movieapi.service;

import com.harshith.movieapi.MovieApiApplication;
import com.harshith.movieapi.dto.MovieDto;
import com.harshith.movieapi.entity.Movies;
import com.harshith.movieapi.exception.ResourceNotFound;
import com.harshith.movieapi.repository.MovieRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final ModelMapper modelMapper;

    public MovieDto createMovie(MovieDto movieDto)
    {
        Movies movie = modelMapper.map(movieDto, Movies.class);
        Movies savedMovie = movieRepository.save(movie);
        return modelMapper.map(savedMovie,MovieDto.class);
    }

    public MovieDto getMovieById(Long id)
    {
        Movies movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Movie not found with id: " + id));

        return modelMapper.map(movie, MovieDto.class);
    }

    public List<MovieDto> getAllMovies()
    {
        List<Movies> fetchAllMovies = movieRepository.findAll();
        return fetchAllMovies.stream()
                .map(movies-> modelMapper.map(movies,MovieDto.class))
                .toList();
    }

    public Page<MovieDto> getAllMovies(int page, int size)
    {
        Pageable pageable = PageRequest.of(page, size);

        Page<Movies> moviesPage = movieRepository.findAll(pageable);

        return moviesPage.map(
                movie -> modelMapper.map(movie, MovieDto.class)
        );
    }

    public MovieDto updateMovie(Long id,MovieDto movieDto)
    {
        Movies movies1 = movieRepository.findById(id).orElseThrow(()->new RuntimeException("movie not found"));
        movies1.setTitle(movieDto.getTitle());
        movies1.setDirector(movieDto.getDirector());
        movies1.setGener(movieDto.getGener());
        movies1.setRating(movieDto.getRating());
        movies1.setReleaseYear(movieDto.getReleaseYear());

        Movies updatedMovie = movieRepository.save(movies1);
        return modelMapper.map(updatedMovie,MovieDto.class);

    }

    public ResponseEntity<String> deleteMovie(Long id)
    {
        Movies movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Movie not found with id: " + id));
        movieRepository.deleteById(id);
        return ResponseEntity.ok("Movie deleted successfully");

    }

    public List<MovieDto> searchMovieByTitle(String title) {
        List<Movies> movies = movieRepository.findByTitleContaining(title);
        if(movies.isEmpty())
        {
            throw new ResourceNotFound("No movies found with title containing: " + title);
        }


        return movies.stream()
                .map(movie -> modelMapper.map(movie, MovieDto.class))
                .toList();
    }

    public List<MovieDto> getMovieByGenre(String genre)
    {
        List<Movies> movies = movieRepository.findByGener(genre);
        if(movies.isEmpty())
        {
            throw new ResourceNotFound("No movies found with genre: " + genre);
        }

        return movies.stream()
                .map(movie -> modelMapper.map(movie, MovieDto.class))
                .toList();
    }

    public List<MovieDto> getMovieByYear(String year)
    {
        List<Movies> movies = movieRepository.findByReleaseYear(year);
        if(movies.isEmpty())
        {
            throw new ResourceNotFound("No movies found with release year: " + year);
        }
        return movies.stream()
                .map(movie -> modelMapper.map(movie, MovieDto.class))
                .toList();
    }
}
