package com.example.finalshop.service;

import org.springframework.stereotype.Service;

import com.example.finalshop.dto.ReviewRequestDTO;
import com.example.finalshop.entity.ProductEntity;
import com.example.finalshop.entity.ReviewEntity;
import com.example.finalshop.repository.ReviewRepository;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final ProductService productService;

    public ReviewService(ReviewRepository reviewRepo, ProductService productService) {
        this.reviewRepo = reviewRepo;
        this.productService = productService;
    }

    public void addReview(Long userId, ReviewRequestDTO dto) {
        ProductEntity product = productService.getById(dto.getProductId());

        ReviewEntity review = new ReviewEntity();
        review.setUserId(userId);
        review.setTitle(dto.getTitle());
        review.setComment(dto.getComment());
        review.setProduct(product);

        reviewRepo.save(review);
    }

    public List<ReviewEntity> getProductReviews(Long productId) {
        return reviewRepo.findByProductId(productId);
    }
}

