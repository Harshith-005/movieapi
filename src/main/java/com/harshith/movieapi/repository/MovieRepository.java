package com.harshith.movieapi.repository;

import com.harshith.movieapi.entity.Movies;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movies, Long> {

    List<Movies> findByTitleContaining(String subTitle);

    List<Movies> findByGener(String gener);

    List<Movies> findByReleaseYear(String year);

    Page<Movies> findByTitleContaining(String subTitle, Pageable pageable);

    Page<Movies> findByGener(String gener,Pageable pageable);

    Page<Movies> findByReleaseYear(String year,Pageable pageable);
}