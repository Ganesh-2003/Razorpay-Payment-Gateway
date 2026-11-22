package com.main.razorpay.merchant.service;

import com.main.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface ApiKeyService{

    ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request);
}
