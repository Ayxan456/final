package com.example.finalshop.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finalshop.dto.ContactRequestDTO;
import com.example.finalshop.service.ContactService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity sendMessage(@Valid @RequestBody ContactRequestDTO req) {
        contactService.saveMessage(req);
        return ResponseEntity.ok(Map.of("message", "Message successfully sent"));
    }
}
