package com.main.razorpay.merchant.service.impl;

import com.main.razorpay.common.exception.ResourceNotFoundException;
import com.main.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.main.razorpay.merchant.entity.Merchant;
import com.main.razorpay.merchant.entity.APIKey;
import com.main.razorpay.merchant.repository.ApiKeyRepository;
import com.main.razorpay.merchant.repository.MerchantRepository;
import com.main.razorpay.merchant.service.ApiKeyService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Builder
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;

    @Override
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("merchant", merchantId));

        String keyId = "rzp" + request.environment().name().toUpperCase() + "big_random_string";
        String rawSecret = "big_random_secret"; //TODO replace with cryptography

        APIKey apiKey = APIKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret) //Encrypt with BCrypt encoder.
                .enviroment(request.environment())
                .build();

        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), keyId, rawSecret, request.environment());

    }
}
