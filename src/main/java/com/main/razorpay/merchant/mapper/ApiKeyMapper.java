package com.main.razorpay.merchant.mapper;

import com.main.razorpay.merchant.dto.response.ApiKeyCreateResponse;
import com.main.razorpay.merchant.dto.response.ApiKeyResponse;
import com.main.razorpay.merchant.entity.APIKey;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {

    ApiKeyCreateResponse toApiKeyCreateResponse(APIKey apiKey);

    List<ApiKeyResponse> toResponseList(List<APIKey> apiKeyList);
}
