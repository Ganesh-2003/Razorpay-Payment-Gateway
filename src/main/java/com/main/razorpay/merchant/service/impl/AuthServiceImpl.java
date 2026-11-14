package com.main.razorpay.merchant.service.impl;

import com.main.razorpay.common.enums.MerchantStatus;
import com.main.razorpay.common.enums.UserRole;
import com.main.razorpay.common.exception.DuplicateResourceException;
import com.main.razorpay.merchant.dto.request.MerchantSignupRequest;
import com.main.razorpay.merchant.dto.response.MerchantResponse;
import com.main.razorpay.merchant.entity.AppUser;
import com.main.razorpay.merchant.entity.Merchant;
import com.main.razorpay.merchant.repository.AppUserRepository;
import com.main.razorpay.merchant.repository.MerchantRepository;
import com.main.razorpay.merchant.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;

    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignupRequest request) {
        if (merchantRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT", "Merchant with email " + request.email() + " already exists");
        }

        Merchant merchant = Merchant.builder()
                .name(request.name())
                .email(request.email())
                .businessType(request.businessType())
                .businessName(request.businessName())
                .status(MerchantStatus.PENDING_KYC)
                .build();

        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password()) //We Need to used Bcrypt
                .role(UserRole.OWNER)
                .build();

        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(), merchant.getName(), merchant.getEmail(),
                merchant.getBusinessName(), merchant.getBusinessType(), merchant.getStatus());
    }
}
