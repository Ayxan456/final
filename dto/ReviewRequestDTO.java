package com.example.finalshop.dto;

import jakarta.validation.constraints.NotBlank;

public class ReviewRequestDTO {
    private Long productId;

    @NotBlank
    private String title;

    @NotBlank
    private String comment;
}
