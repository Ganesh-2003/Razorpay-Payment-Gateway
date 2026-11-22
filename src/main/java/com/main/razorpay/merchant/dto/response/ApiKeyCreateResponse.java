package com.main.razorpay.merchant.dto.response;

import com.main.razorpay.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse (UUID id,
                                    String KeyId,
                                    String KeySecret,
                                    Environment environment){
}
