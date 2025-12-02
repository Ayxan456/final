package com.example.finalshop.service;


import com.bookshop.developia.dto.OrderRequestDTO;
import com.bookshop.developia.dto.OrderResponseDTO;
import com.bookshop.developia.entity.OrderEntity;
import com.bookshop.developia.entity.OrderItemEntity;
import com.bookshop.developia.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService; 

    
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO request, String customerEmail) {

        double total = 0.0;

        var itemsEntities = request.getItems().stream().map(itemReq -> {
            var product = productService.getProductById(itemReq.getProductId());
            
            if (product == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product not found: " + itemReq.getProductId());
            }

            if (product.getStock() < itemReq.getQuantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Insufficient stock for product: " + product.getBrand() + " " + product.getModel());
            }

            double unitPrice = product.getPrice();
            total += unitPrice * itemReq.getQuantity();

            return OrderItemEntity.builder()
                    .productId(product.getId())
                    .productName(product.getBrand() + " " + product.getModel())
                    .quantity(itemReq.getQuantity())
                    .price(unitPrice)
                    .build();
        }).collect(Collectors.toList());

        
        String transactionId = UUID.randomUUID().toString();

        OrderEntity order = OrderEntity.builder()
                .customerEmail(customerEmail)
                .shippingAddress(request.getShippingAddress())
                .totalPrice(total)
                .status(OrderStatus.ACCEPTED)
                .transactionId(transactionId)
                .build();

        OrderEntity savedOrder = orderRepository.save(order);

        for (OrderItemEntity item : itemsEntities) {
            item.setOrder(savedOrder);
        }
        savedOrder.setItems(itemsEntities);

        for (OrderItemEntity item : itemsEntities) {
            productService.reduceStock(item.getProductId(), item.getQuantity());
        }

        savedOrder = orderRepository.save(savedOrder);

        List<OrderItemDetailsResponse> itemResponses = savedOrder.getItems().stream()
                .map(it -> OrderItemDetailsResponse.builder()
                        .productId(it.getProductId())
                        .productName(it.getProductName())
                        .quantity(it.getQuantity())
                        .price(it.getPrice())
                        .build())
                .collect(Collectors.toList());

        return OrderResponseDTO.builder()
                .orderId(savedOrder.getId())
                .transactionId(savedOrder.getTransactionId())
                .totalPrice(savedOrder.getTotalPrice())
                .shippingAddress(savedOrder.getShoppingAddress())
                .status(savedOrder.getStatus().name())
                .createdAt(savedOrder.getCreatedAt())
                .items(itemResponses)
                .build();
    }

   
    public List<OrderResponseDTO> getOrdersByCustomer(String customerEmail) {
        var orders = orderRepository.findByCustomerEmailOrderByCreatedAtDesc(customerEmail);
        return orders.stream().map(this::toResponse).collect(Collectors.toList());
    }

  
    public List<OrderResponseDTO> getAllSales() {
        var orders = orderRepository.findAll();
        return orders.stream().map(this::toResponse).collect(Collectors.toList());
    }

    private OrderResponseDTO toResponse(OrderEntity order) {
        var items = order.getItems().stream()
                .map(it -> OrderItemDetailsResponse.builder()
                        .productId(it.getProductId())
                        .productName(it.getProductName())
                        .quantity(it.getQuantity())
                        .price(it.getPrice())
                        .build())
                .collect(Collectors.toList());

        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .transactionId(order.getTransactionId())
                .totalPrice(order.getTotalPrice())
                .shippingAddress(order.getShippingAddress())
                .status(order.getStatus().name())
                .createdAt(order.getCreatedAt())
                .items(items)
                .build();
    }
}
