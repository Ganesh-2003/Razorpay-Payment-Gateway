package com.main.razorpay.payment.service;

import com.main.razorpay.payment.dto.request.CreateOrderRequest;
import com.main.razorpay.payment.dto.response.PaymentResponse;
import com.main.razorpay.payment.dto.response.OrderResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface OrderService {
    OrderResponse createOrder(UUID merchantId, CreateOrderRequest request);

    OrderResponse getById(UUID merchantId, UUID orderId);

    OrderResponse cancel(UUID merchantId, UUID orderId);

    List<PaymentResponse> listPayments(UUID merchantId, UUID orderId);
}
