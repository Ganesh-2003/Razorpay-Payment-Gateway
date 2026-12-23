package com.main.razorpay.merchant.service.impl;

import com.main.razorpay.common.exception.ResourceNotFoundException;
import com.main.razorpay.common.util.RandomizerUtil;
import com.main.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.main.razorpay.merchant.dto.response.ApiKeyResponse;
import com.main.razorpay.merchant.entity.Merchant;
import com.main.razorpay.merchant.entity.APIKey;
import com.main.razorpay.merchant.mapper.ApiKeyMapper;
import com.main.razorpay.merchant.repository.ApiKeyRepository;
import com.main.razorpay.merchant.repository.MerchantRepository;
import com.main.razorpay.merchant.service.ApiKeyService;
import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Builder
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;
    private final ApiKeyMapper apiKeyMapper;

    @Override
    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(()-> new ResourceNotFoundException("merchant", merchantId));

        String keyId = "rzp" + request.environment().name().toUpperCase() + RandomizerUtil.randomBase64(24);
        String rawSecret = RandomizerUtil.randomBase64(40);

        APIKey apiKey = APIKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)
                .environment(request.environment())
                .build();

        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), keyId, rawSecret, request.environment());

        //return apiKeyMapper.toApiKeyCreateResponse(apiKey);

    }

    @Override
    public List<ApiKeyResponse> listByMerchant_Id(UUID merchantId) {
        return apiKeyMapper.toResponseList(apiKeyRepository.findByMerchant_Id(merchantId));
    }

    @Override
    @Transactional
    public void revoke(UUID merchantId, UUID apiKeyId) {
        APIKey apikey = apiKeyRepository.findById(apiKeyId)
                .filter(k->k.getMerchant().getId().equals(merchantId))
                .orElseThrow(()-> new ResourceNotFoundException("apiKey", apiKeyId));

        apikey.setEnabled(false);
        apiKeyRepository.save(apikey);
    }

    @Override
    @Transactional
    public @Nullable ApiKeyCreateResponse rotateKey(UUID merchantId, UUID keyId) {
        APIKey apikey = apiKeyRepository.findById(keyId)
                .filter(k->k.getMerchant().getId().equals(merchantId))
                .orElseThrow(()-> new ResourceNotFoundException("apiKey", keyId));

        if(!apikey.isEnabled()) {
            throw new RuntimeException("Cannot rotate a disabled API key");
        }

        String newRawSecret = RandomizerUtil.randomBase64(40);
        apikey.setPreviousKeySecretHash(apikey.getKeySecretHash());
        apikey.setKeySecretHash(newRawSecret);
        apikey.setRotatedAt(LocalDateTime.now());
        apikey.setGracePeriodExpiresAt(LocalDateTime.now().plusHours(24));
        apikey = apiKeyRepository.save(apikey);

        return new ApiKeyCreateResponse(apikey.getId(), apikey.getKeyId(), newRawSecret, apikey.getEnvironment());
    }

}
