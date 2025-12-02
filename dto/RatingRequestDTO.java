package com.example.finalshop.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RatingRequestDTO {

    @NotNull
    private Long productId;

    @Max(3)
    @Min(1)
    private Integer rating;
}
