package com.main.razorpay.operations;

import com.main.razorpay.common.entity.BaseEntity;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;

import java.util.UUID;

@Embeddable
public class SettlementPaymentId extends BaseEntity {

    private UUID settlementId;
    private UUID paymentId;
}
