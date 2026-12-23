package com.main.razorpay.payment.dto.request;

import com.main.razorpay.common.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.Map;
import java.util.UUID;


public record PaymentInitRequestDto(
        @NotNull(message = "Order ID is required")
        UUID orderId,

        @NotNull(message = "Payment method is required")
        PaymentMethod method,

        Map<String, Object> methodDetails

) {
}
