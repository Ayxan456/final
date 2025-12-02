package com.example.finalshop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @NotBlank(message = "Username boş ola bilməz")
    private String username;

    @NotBlank(message = "Password boş ola bilməz")
    private String password;
}