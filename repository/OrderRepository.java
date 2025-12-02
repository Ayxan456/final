package com.example.finalshop.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshop.developia.entity.OrderEntity;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    List<OrderEntity> findByCustomerEmailOrderByCreatedAtDesc(String customerEmail);
}
