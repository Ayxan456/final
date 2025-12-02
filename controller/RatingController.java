package com.example.finalshop.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookshop.developia.service.RatingService;
import com.example.finalshop.dto.RatingRequestDTO;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PostMapping
    public ResponseEntity addRating(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody RatingRequestDTO dto
    ) {

        ratingService.addRating(userId, dto);

        return ResponseEntity.ok(Map.of("message", "Rating added"));
    }
}
