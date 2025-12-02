package com.example.finalshop.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDetailsResponse {
    private String productId;
    
    private String productName;
    
    private Integer quantity;
    
    private Double price; 
}
