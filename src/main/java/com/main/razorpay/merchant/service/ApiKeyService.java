package com.main.razorpay.merchant.service;

import com.main.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.main.razorpay.merchant.dto.response.ApiKeyResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface ApiKeyService{

    ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request);

    List<ApiKeyResponse> listByMerchant_Id(UUID merchantId);

    void revoke(UUID merchantId, UUID apiKeyId);

    ApiKeyCreateResponse rotateKey(UUID merchantId, UUID keyId);
}
