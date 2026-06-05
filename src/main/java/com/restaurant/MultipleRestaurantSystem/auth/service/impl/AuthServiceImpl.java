package com.restaurant.MultipleRestaurantSystem.auth.service.impl;

import com.restaurant.MultipleRestaurantSystem.auth.dto.request.SendOtpRequest;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.auth.entity.OtpVerification;
import com.restaurant.MultipleRestaurantSystem.auth.provider.AuthIdentity;
import com.restaurant.MultipleRestaurantSystem.auth.provider.IdentityResolver;
import com.restaurant.MultipleRestaurantSystem.auth.repository.OtpVerificationRepository;
import com.restaurant.MultipleRestaurantSystem.auth.service.AuthService;
import com.restaurant.MultipleRestaurantSystem.auth.service.EmailService;
import com.restaurant.MultipleRestaurantSystem.auth.service.OtpService;
import com.restaurant.MultipleRestaurantSystem.common.constants.AppConstants;
import com.restaurant.MultipleRestaurantSystem.exception.InvalidOtpException;
import com.restaurant.MultipleRestaurantSystem.exception.OtpExpiredException;
import com.restaurant.MultipleRestaurantSystem.exception.ResourceNotFoundException;
import com.restaurant.MultipleRestaurantSystem.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    private final IdentityResolver identityResolver;

    private final OtpVerificationRepository
            otpVerificationRepository;

    private final OtpService otpService;

    private final EmailService emailService;

    private final JwtUtil jwtUtil;

    @Override
    public OtpResponse sendOtp(
            SendOtpRequest request
    ) {

        AuthIdentity identity =
                identityResolver.findIdentity(
                        request.getEmail()
                );

        if (!identity.isActive()) {

            throw new ResourceNotFoundException(
                    "Account is inactive"
            );
        }

        String otp =
                otpService.generateOtp();

        OtpVerification otpVerification =
                OtpVerification.builder()
                        .email(
                                request.getEmail()
                        )
                        .otp(
                                otp
                        )
                        .verified(false)
                        .expiryTime(
                                LocalDateTime.now()
                                        .plusMinutes(
                                                AppConstants
                                                        .OTP_EXPIRY_MINUTES
                                        )
                        )
                        .build();

        otpVerificationRepository.save(
                otpVerification
        );

        emailService.sendOtp(
                request.getEmail(),
                otp
        );

        return OtpResponse.builder()
                .message(
                        "OTP sent successfully"
                )
                .build();
    }


    @Override
    public JwtResponse verifyOtp(
            VerifySignupOtpRequest request
    ) {

        OtpVerification otpVerification =
                otpVerificationRepository
                        .findTopByEmailOrderByIdDesc(
                                request.getEmail()
                        )
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "OTP not found"
                                        )
                        );

        if (!otpVerification.getOtp()
                .equals(
                        request.getOtp()
                )) {

            throw new InvalidOtpException(
                    "Invalid OTP"
            );
        }

        if (otpVerification.getExpiryTime()
                .isBefore(
                        LocalDateTime.now()
                )) {

            throw new OtpExpiredException(
                    "OTP expired"
            );
        }

        AuthIdentity identity =
                identityResolver.findIdentity(
                        request.getEmail()
                );

        String token =
                jwtUtil.generateToken(
                        identity.getId(),
                        identity.getEmail(),
                        identity.getRole()
                );

        otpVerification.setVerified(
                true
        );

        otpVerificationRepository.save(
                otpVerification
        );

        return JwtResponse.builder()
                .token(token)
                .userId(
                        identity.getId()
                )
                .email(
                        identity.getEmail()
                )
                .role(
                        identity.getRole().name()
                )
                .build();
    }
}