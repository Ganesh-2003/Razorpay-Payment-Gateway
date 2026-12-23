package com.main.razorpay.payment.mapper;

import com.main.razorpay.payment.dto.response.PaymentResponse;
import com.main.razorpay.payment.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {

    @Mapping(target = "orderId", source = "record.id")
    PaymentResponse toResponse(Payment payment);


    List<PaymentResponse> toResponseList(List<Payment> payments);

}
