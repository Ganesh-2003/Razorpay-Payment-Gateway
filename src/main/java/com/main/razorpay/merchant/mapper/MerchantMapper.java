package com.main.razorpay.merchant.mapper;

import com.main.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.main.razorpay.merchant.dto.response.MerchantResponse;
import com.main.razorpay.merchant.entity.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.awt.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {

    Merchant toEntityFromSignupRequest(MerchantSignupRequest request);

    MerchantResponse toResponse(Merchant merchant);
}
