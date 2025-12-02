package com.example.finalshop.service;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.finalshop.entity.ProductEntity;
import com.example.finalshop.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepo;

    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    public Page<ProductEntity> filterProducts(
            int page, int size,
            String search, Long categoryId, Double rating,
            String sortBy
    ) {
		return null;
	}
    

    public ProductEntity getById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }


}
