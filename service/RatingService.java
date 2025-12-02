package com.example.finalshop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bookshop.developia.entity.RatingEntity;
import com.bookshop.developia.repository.RatingRepository;
import com.example.finalshop.dto.RatingRequestDTO;
import com.example.finalshop.entity.ProductEntity;

@Service
public class RatingService {

    private final RatingRepository ratingRepo;
    private final ProductService productService;

    public RatingService(RatingRepository ratingRepo, ProductService productService) {
        this.ratingRepo = ratingRepo;
        this.productService = productService;
    }

    public void addRating(Long userId, RatingRequestDTO dto) {

        ProductEntity product = productService.getById(dto.getProductId());

        RatingEntity rating = new RatingEntity();
        rating.setUserId(userId);
        rating.setRating(dto.getRating());
        rating.setProduct(product);

        ratingRepo.save(rating);

        List<RatingEntity> allRatings = ratingRepo.findByProductId(product.getId());

        double avg = allRatings.stream()
                .mapToInt(RatingEntity::getRating)
                .average()
                .orElse(0.0);

        productService.updateAverageRating(product.getId(), avg);
    }
}
