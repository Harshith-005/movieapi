package com.harshith.movieapi.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movies {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "please provide title")
    private String title;
    @NotBlank(message = "please provide name")
    private String director;
    @NotBlank(message = "Please provide gener")
    private String gener;
    private Long rating;
    @Pattern(
            regexp = "^\\d{4}$",
            message = "Year must be exactly 4 digits"
    )
    private String releaseYear;
}
