package com.example.finalshop.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.bookshop.developia.dto.OrderRequestDTO;
import com.bookshop.developia.dto.OrderResponseDTO;
import com.bookshop.developia.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {

    private final OrderService orderService;

    
    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @RequestHeader(value = "X-Customer-Email", required = false) String customerEmail,
            @RequestBody @Validated OrderRequestDTO request
    ) {
        OrderResponseDTO resp = orderService.placeOrder(request, customerEmail);
        return ResponseEntity.ok(resp);
    }

    
    @GetMapping("/by-customer-orders")
    public ResponseEntity<List<OrderResponseDTO>> getByCustomer(
            @RequestHeader("X-Customer-Email") String customerEmail
    ) {
        var list = orderService.getOrdersByCustomer(customerEmail);
        return ResponseEntity.ok(list);
    }

   
    @GetMapping("/owner-sales")
    public ResponseEntity<List<OrderResponseDTO>> getOwnerSales() {
        var list = orderService.getAllSales();
        return ResponseEntity.ok(list);
    }
}
