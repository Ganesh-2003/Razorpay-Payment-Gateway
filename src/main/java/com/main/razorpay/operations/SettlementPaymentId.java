package com.main.razorpay.operations;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;

import java.util.UUID;

@Embeddable
public class SettlementPaymentId {

    private UUID settlementId;
    private UUID paymentId;
}
