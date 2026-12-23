package com.main.razorpay.payment.repository;

import com.main.razorpay.payment.entity.OrderRecord;
import com.main.razorpay.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    List<Payment> findByRecord(OrderRecord record);
}
