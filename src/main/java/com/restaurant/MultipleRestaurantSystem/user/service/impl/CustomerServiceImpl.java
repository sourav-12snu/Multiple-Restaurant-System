package com.restaurant.MultipleRestaurantSystem.user.service.impl;
import com.restaurant.MultipleRestaurantSystem.security.JwtUtil;
import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.auth.entity.PendingCustomerRegistration;
import com.restaurant.MultipleRestaurantSystem.auth.repository.PendingCustomerRegistrationRepository;
import com.restaurant.MultipleRestaurantSystem.auth.service.EmailService;
import com.restaurant.MultipleRestaurantSystem.auth.service.OtpService;
import com.restaurant.MultipleRestaurantSystem.common.constants.AppConstants;
import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import com.restaurant.MultipleRestaurantSystem.common.enums.UserStatus;
import com.restaurant.MultipleRestaurantSystem.exception.DuplicateResourceException;
import com.restaurant.MultipleRestaurantSystem.exception.InvalidOtpException;
import com.restaurant.MultipleRestaurantSystem.exception.OtpExpiredException;
import com.restaurant.MultipleRestaurantSystem.exception.ResourceNotFoundException;

import com.restaurant.MultipleRestaurantSystem.user.dto.request.CustomerSignupRequest;
import com.restaurant.MultipleRestaurantSystem.user.entity.User;
import com.restaurant.MultipleRestaurantSystem.user.mapper.UserMapper;
import com.restaurant.MultipleRestaurantSystem.user.repository.UserRepository;
import com.restaurant.MultipleRestaurantSystem.user.service.CustomerService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final UserRepository userRepository;

    private final JwtUtil jwtUtil;

    private final PendingCustomerRegistrationRepository pendingCustomerRepository;


    private final EmailService emailService;

    private final OtpService otpService;

    private final UserMapper userMapper;

    @Transactional
    @Override
    public OtpResponse signup(
            CustomerSignupRequest request
    ) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already registered"
            );
        }

        String otp = otpService.generateOtp();

        System.out.println("STEP-1");
        PendingCustomerRegistration pending =
                pendingCustomerRepository
                        .findByEmail(
                                request.getEmail()
                        )
                        .orElse(
                                new PendingCustomerRegistration()
                        );

        pending.setName(
                request.getName()
        );

        pending.setEmail(
                request.getEmail()
        );

        pending.setPhone(
                request.getPhone()
        );

        pending.setOtp(
                otp
        );

        pending.setVerified(
                false
        );

        pending.setExpiryTime(
                LocalDateTime.now()
                        .plusMinutes(
                                AppConstants
                                        .OTP_EXPIRY_MINUTES
                        )
        );

        pendingCustomerRepository.save(
                pending
        );
        System.out.println("STEP-2");
        emailService.sendOtp(
                request.getEmail(),
                otp
        );
        System.out.println("STEP-3");
        return OtpResponse.builder()
                .message(
                        AppConstants.OTP_SENT_SUCCESS
                )
                .build();
    }

    @Override
    public JwtResponse verifySignupOtp(
            VerifySignupOtpRequest request
    ) {

        PendingCustomerRegistration pending =
                pendingCustomerRepository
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

        User user =
                User.builder()
                        .name(
                                pending.getName()
                        )
                        .email(
                                pending.getEmail()
                        )
                        .phone(
                                pending.getPhone()
                        )
                        .role(Role.CUSTOMER)
                        .status(UserStatus.ACTIVE)
                        .build();

        User savedUser =
                userRepository.save(user);

        pendingCustomerRepository
                .delete(pending);



        String token =
                jwtUtil.generateToken(
                        savedUser.getId(),
                        savedUser.getEmail(),
                        savedUser.getRole()
                );

        return JwtResponse.builder()
                .token(token)
                .userId(savedUser.getId())
                .email(savedUser.getEmail())
                .role(
                        savedUser.getRole().name()
                )
                .build();

    }
}