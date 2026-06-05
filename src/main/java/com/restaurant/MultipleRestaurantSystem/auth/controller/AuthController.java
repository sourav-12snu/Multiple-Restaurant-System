package com.restaurant.MultipleRestaurantSystem.auth.controller;

import com.restaurant.MultipleRestaurantSystem.auth.dto.request.SendOtpRequest;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.auth.service.AuthService;
import com.restaurant.MultipleRestaurantSystem.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse<OtpResponse>>
    sendOtp(
            @Valid
            @RequestBody
            SendOtpRequest request
    ) {

        OtpResponse response =
                authService.sendOtp(
                        request
                );

        return ResponseEntity.ok(
                ApiResponse.<OtpResponse>builder()
                        .success(true)
                        .message(
                                "OTP sent successfully"
                        )
                        .data(response)
                        .build()
        );
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<JwtResponse>>
    verifyOtp(
            @Valid
            @RequestBody
            VerifySignupOtpRequest request
    ) {

        JwtResponse response =
                authService.verifyOtp(
                        request
                );

        return ResponseEntity.ok(
                ApiResponse.<JwtResponse>builder()
                        .success(true)
                        .message(
                                "Login successful"
                        )
                        .data(response)
                        .build()
        );
    }
}