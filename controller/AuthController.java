package com.example.finalshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finalshop.dto.JwtResponse;
import com.example.finalshop.dto.LoginRequestDTO;
import com.example.finalshop.exception.CustomException;
import com.example.finalshop.exception.Messages;
import com.example.finalshop.service.AuthService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping(path="/auth")
public class AuthController {
	@Autowired
    private AuthService authService;

    @PostMapping(path="/login")
    public ResponseEntity<JwtResponse> authenticateUser(
        @Valid @RequestBody LoginRequestDTO loginRequest,
        BindingResult result) {

        if (result.hasErrors()) {
            throw new CustomException(Messages.VALIDATION_FAILED, result);
        }

        JwtResponse response = authService.authenticateUser(loginRequest);

        return ResponseEntity.ok(response);
    }

	
}
