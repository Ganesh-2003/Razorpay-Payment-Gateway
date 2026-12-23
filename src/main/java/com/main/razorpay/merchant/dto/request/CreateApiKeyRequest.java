package com.main.razorpay.merchant.dto.request;

import com.main.razorpay.common.enums.Environment;

import java.util.UUID;

public record CreateApiKeyRequest (Environment environment) {

}
