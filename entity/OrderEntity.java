package com.example.finalshop.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bookshop.developia.entity.OrderItemEntity;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true)
    private String customerEmail;

    @Column(nullable = false, length = 600)
    private String shoppingAddress;

    @Column(nullable = false)
    private Double totalPrice;


    @Column(nullable = true, unique = true)
    private String transactionId;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
