package com.example.finalshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshop.developia.entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

}
