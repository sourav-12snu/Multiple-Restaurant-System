package com.restaurant.MultipleRestaurantSystem.restaurant.service.impl;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.auth.entity.PendingRestaurantRegistration;
import com.restaurant.MultipleRestaurantSystem.auth.repository.PendingRestaurantRegistrationRepository;
import com.restaurant.MultipleRestaurantSystem.auth.service.EmailService;
import com.restaurant.MultipleRestaurantSystem.auth.service.OtpService;
import com.restaurant.MultipleRestaurantSystem.common.constants.AppConstants;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import com.restaurant.MultipleRestaurantSystem.exception.DuplicateResourceException;
import com.restaurant.MultipleRestaurantSystem.exception.InvalidOtpException;
import com.restaurant.MultipleRestaurantSystem.exception.OtpExpiredException;
import com.restaurant.MultipleRestaurantSystem.exception.ResourceNotFoundException;
import com.restaurant.MultipleRestaurantSystem.restaurant.dto.request.RestaurantSignupRequest;
import com.restaurant.MultipleRestaurantSystem.restaurant.entity.Restaurant;
import com.restaurant.MultipleRestaurantSystem.restaurant.repository.RestaurantRepository;
import com.restaurant.MultipleRestaurantSystem.restaurant.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl
        implements RestaurantService {

    private final RestaurantRepository restaurantRepository;

    private final PendingRestaurantRegistrationRepository
            pendingRestaurantRepository;

    private final EmailService emailService;

    private final OtpService otpService;

    @Transactional
    @Override
    public OtpResponse signup(
            RestaurantSignupRequest request
    ) {

        if (restaurantRepository.existsByEmail(
                request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already registered"
            );
        }

        if (restaurantRepository.existsByGstNumber(
                request.getGstNumber())) {

            throw new DuplicateResourceException(
                    "GST already registered"
            );
        }

        String otp =
                otpService.generateOtp();

        pendingRestaurantRepository
                .deleteByEmail(
                        request.getEmail()
                );

        PendingRestaurantRegistration pending =
                PendingRestaurantRegistration
                        .builder()
                        .restaurantName(
                                request.getRestaurantName()
                        )
                        .ownerName(
                                request.getOwnerName()
                        )
                        .email(
                                request.getEmail()
                        )
                        .phone(
                                request.getPhone()
                        )
                        .address(
                                request.getAddress()
                        )
                        .gstNumber(
                                request.getGstNumber()
                        )
                        .restaurantMode(
                                request.getRestaurantMode()
                        )
                        .otp(otp)
                        .verified(false)
                        .expiryTime(
                                LocalDateTime.now()
                                        .plusMinutes(
                                                AppConstants
                                                        .OTP_EXPIRY_MINUTES
                                        )
                        )
                        .build();

        pendingRestaurantRepository
                .save(pending);

        emailService.sendOtp(
                request.getEmail(),
                otp
        );

        return OtpResponse.builder()
                .message(
                        AppConstants.OTP_SENT_SUCCESS
                )
                .build();
    }

    @Override
    public OtpResponse verifySignupOtp(
            VerifySignupOtpRequest request
    ) {

        PendingRestaurantRegistration pending =
                pendingRestaurantRepository
                        .findByEmail(
                                request.getEmail()
                        )
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Registration not found"
                                        )
                        );

        if (!pending.getOtp()
                .equals(request.getOtp())) {

            throw new InvalidOtpException(
                    "Invalid OTP"
            );
        }

        if (pending.getExpiryTime()
                .isBefore(
                        LocalDateTime.now()
                )) {

            throw new OtpExpiredException(
                    "OTP expired"
            );
        }

        Restaurant restaurant =
                Restaurant.builder()
                        .restaurantName(
                                pending.getRestaurantName()
                        )
                        .ownerName(
                                pending.getOwnerName()
                        )
                        .email(
                                pending.getEmail()
                        )
                        .phone(
                                pending.getPhone()
                        )
                        .address(
                                pending.getAddress()
                        )
                        .gstNumber(
                                pending.getGstNumber()
                        )
                        .restaurantMode(
                                pending.getRestaurantMode()
                        )
                        .status(
                                RestaurantStatus
                                        .PENDING_APPROVAL
                        )
                        .build();

        restaurantRepository
                .save(restaurant);

        pendingRestaurantRepository
                .delete(pending);

        return OtpResponse.builder()
                .message(
                        "Restaurant registration completed. Waiting for Super Admin approval."
                )
                .build();
    }
}