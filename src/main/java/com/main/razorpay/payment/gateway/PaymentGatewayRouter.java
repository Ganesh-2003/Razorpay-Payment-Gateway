package com.main.razorpay.payment.gateway;

import com.main.razorpay.common.enums.PaymentMethod;
import com.main.razorpay.payment.gateway.dto.PaymentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PaymentGatewayRouter {

    private final Map<PaymentMethod, PaymentAdapter> paymentAdapters;

    public void initiate(PaymentRequest request) {
        PaymentAdapter adapter = paymentAdapters.get(request.method());
        adapter.initiate(request);
    }
}
