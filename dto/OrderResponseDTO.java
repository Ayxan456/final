package com.example.finalshop.dto;


import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
    private String orderId;
    
    private String transactionId;
    
    private Double totalPrice;
    
    private String shoppingAddress;
    
    private String status;
    private List<OrderItemDetailsResponse> items;
}
