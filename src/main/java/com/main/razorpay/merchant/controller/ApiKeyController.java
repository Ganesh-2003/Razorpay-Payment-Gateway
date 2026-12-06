package com.main.razorpay.merchant.controller;

import com.main.razorpay.merchant.dto.request.CreateApiKeyRequest;
import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.main.razorpay.merchant.dto.response.ApiKeyResponse;
import com.main.razorpay.merchant.entity.APIKey;
import com.main.razorpay.merchant.service.ApiKeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/v1/merchants/{merchantId}/api-keys")
@RequiredArgsConstructor
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    @PostMapping
    public ResponseEntity<ApiKeyCreateResponse> create(@PathVariable UUID merchantId,
                                                       @Valid @RequestBody CreateApiKeyRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiKeyService.create(merchantId, request));

    }

    @GetMapping
    public ResponseEntity<List<ApiKeyResponse>> list(@PathVariable UUID merchantId) {
        return ResponseEntity.ok(apiKeyService.listByMerchant_Id(merchantId));
    }

    @DeleteMapping
    public ResponseEntity<Void> revoke(@PathVariable UUID merchantId, @PathVariable UUID apiKeyId) {
        // Implement the revoke logic here
        apiKeyService.revoke(merchantId, apiKeyId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{keyId}/rotate")
    public ResponseEntity<ApiKeyCreateResponse> rotateKey(@PathVariable UUID merchantId, @PathVariable UUID keyId) {
        // Implement the rotate key logic here
        ApiKeyCreateResponse rotatedKeyResponse = apiKeyService.rotateKey(merchantId, keyId);
        return ResponseEntity.ok(rotatedKeyResponse);
    }
}
