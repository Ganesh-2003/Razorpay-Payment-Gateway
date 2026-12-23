package com.main.razorpay.payment.service;

import com.main.razorpay.payment.dto.request.PaymentInitRequestDto;
import com.main.razorpay.payment.dto.response.PaymentResponse;
import com.main.razorpay.payment.service.Impl.PaymentServiceImpl;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse initiate(UUID merchantId, PaymentInitRequestDto request);
}
