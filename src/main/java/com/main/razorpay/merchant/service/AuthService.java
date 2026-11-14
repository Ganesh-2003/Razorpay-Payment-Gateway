package com.main.razorpay.merchant.service;

import com.main.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.main.razorpay.merchant.dto.response.MerchantResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {

    MerchantResponse signup(MerchantSignupRequest request);
}
