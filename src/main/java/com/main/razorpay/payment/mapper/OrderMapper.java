package com.main.razorpay.payment.mapper;

import com.main.razorpay.payment.dto.response.OrderResponse;
import com.main.razorpay.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {


    OrderResponse toOrderResponse(OrderRecord order);
}
