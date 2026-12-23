package com.main.razorpay.payment.service.Impl;

import com.main.razorpay.common.enums.OrderStatus;
import com.main.razorpay.common.enums.PaymentStatus;
import com.main.razorpay.common.exception.BusinessRuleViolationException;
import com.main.razorpay.payment.dto.request.PaymentInitRequestDto;
import com.main.razorpay.payment.dto.response.PaymentResponse;
import com.main.razorpay.payment.entity.OrderRecord;
import com.main.razorpay.payment.entity.Payment;
import com.main.razorpay.payment.gateway.PaymentGatewayRouter;
import com.main.razorpay.payment.gateway.dto.PaymentRequest;
import com.main.razorpay.payment.repository.OrderRepository;
import com.main.razorpay.payment.repository.PaymentRepository;
import com.main.razorpay.payment.service.PaymentService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentGatewayRouter paymentGatewayRouter;


    @Override
    public PaymentResponse initiate(UUID merchantId, PaymentInitRequestDto request) {
        OrderRecord order = orderRepository.findByIdAndMerchantId(request.orderId(), merchantId)
                .orElseThrow(() -> new RuntimeException("Order not found for the given merchant"));

        if(order.getOrderStatus() != OrderStatus.CREATED && order.getOrderStatus() != OrderStatus.ATTEMPTED) {
            throw new BusinessRuleViolationException("INVALID_ORDER_STATUS", "Order is not in a valid state for payment initiation");
        }

        order.setOrderStatus(OrderStatus.ATTEMPTED);
        order.setAttempts(order.getAttempts() + 1);

        Payment payment = Payment.builder()
                .record(order)
                .merchantId(merchantId)
                .amount(order.getAmount())
                .status(PaymentStatus.CREATED)
                .method(request.method())
                .methodDetails(request.methodDetails())
                .build();

        payment = paymentRepository.save(payment);

        PaymentRequest paymentRequest = new PaymentRequest(
                payment.getId(),
                request.orderId(),
                merchantId,
                order.getAmount(),
                request.method(),
                request.methodDetails()
        );

        paymentGatewayRouter.initiate(paymentRequest);

        return null;
    }
}
