package com.restaurant.MultipleRestaurantSystem.user.controller;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.common.dto.ApiResponse;
import com.restaurant.MultipleRestaurantSystem.user.dto.request.CustomerSignupRequest;
import com.restaurant.MultipleRestaurantSystem.user.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerRegistrationController {
    private final CustomerService customerService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<OtpResponse>>
    signup(
            @Valid
            @RequestBody
            CustomerSignupRequest request
    ) {

        OtpResponse response =
                customerService.signup(request);

        return ResponseEntity.ok(
                ApiResponse.<OtpResponse>builder()
                        .success(true)
                        .message("OTP sent successfully")
                        .data(response)
                        .build()
        );
    }

    @PostMapping("/verify-signup-otp")
    public ResponseEntity<ApiResponse<JwtResponse>>
    verifySignupOtp(
            @Valid
            @RequestBody
            VerifySignupOtpRequest request
    ) {

        JwtResponse response =
                customerService.verifySignupOtp(
                        request
                );

        return ResponseEntity.ok(
                ApiResponse.<JwtResponse>builder()
                        .success(true)
                        .message(
                                "Customer registered successfully"
                        )
                        .data(response)
                        .build()
        );
    }
}