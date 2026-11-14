package com.main.razorpay.merchant.dto.response;

import com.main.razorpay.common.enums.BusinessType;
import com.main.razorpay.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}
