package com.example.finalshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finalshop.dto.RegisterRequestDTO;
import com.example.finalshop.dto.UserDetailsResponseDTO;
import com.example.finalshop.service.UserService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO req) {
        userService.register(req);
        return ResponseEntity.ok("User successfully registered");
    }

    @GetMapping("/get-details")
    public ResponseEntity<UserDetailsResponseDTO> getMyDetails(Authentication auth) {
        String username = auth.getName();
        UserDetailsResponseDTO dto = userService.getUserDetails(username);
        return ResponseEntity.ok(dto);
    }
}