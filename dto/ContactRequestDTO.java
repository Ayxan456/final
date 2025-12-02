package com.example.finalshop.dto;

import jakarta.validation.constraints.NotBlank;

public class ContactRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Message is required")
    private String message;

    // Getters & Setters
}
