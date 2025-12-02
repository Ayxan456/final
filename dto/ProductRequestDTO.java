package com.example.finalshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductRequestDTO {

    private Long id;

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @NotBlank
    private String description;

    @NotBlank
    private String imageUrl;

    @NotNull
    private Double price;

    @NotNull
    private Long categoryId;

}
