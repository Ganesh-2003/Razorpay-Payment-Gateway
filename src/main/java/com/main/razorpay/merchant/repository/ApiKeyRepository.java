package com.main.razorpay.merchant.repository;


import com.main.razorpay.merchant.entity.APIKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApiKeyRepository extends JpaRepository<APIKey, UUID> {
    List<APIKey> findByMerchant_Id(UUID merchantId);
}
