package com.harshith.movieapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class MovieDto {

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
