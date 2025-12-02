package com.example.finalshop.dto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshop.developia.entity.RatingEntity;

public interface RatingRepository extends JpaRepository<RatingEntity, Long> {
    List<RatingEntity> findByProductId(Long productId);
}
