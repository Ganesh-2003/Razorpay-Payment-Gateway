package com.main.razorpay.payment.controller;


import com.main.razorpay.payment.dto.request.CreateOrderRequest;
import com.main.razorpay.payment.dto.response.OrderResponse;
import com.main.razorpay.payment.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    UUID merchantId = UUID.fromString("a97428d8-1727-4a96-9903-9751f0a40a6f"); //TODO : replace it with Merchant Context

    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid CreateOrderRequest request) {
        OrderResponse response = orderService.createOrder(merchantId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
