package com.example.finalshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookshop.developia.dto.CategoryResponseDTO;
import com.bookshop.developia.service.CategoryService;



@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	 @Autowired
	    private CategoryService categoryService;

	   
	    @GetMapping
	    public ResponseEntity<CategoryResponseDTO> getAll() {
	        return ResponseEntity.ok(categoryService.getAllCategories());
	    }

}