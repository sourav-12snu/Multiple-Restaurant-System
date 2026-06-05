package com.restaurant.MultipleRestaurantSystem.restaurant.controller;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.common.dto.ApiResponse;
import com.restaurant.MultipleRestaurantSystem.restaurant.dto.request.RestaurantSignupRequest;
import com.restaurant.MultipleRestaurantSystem.restaurant.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService
            restaurantService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<OtpResponse>>
    signup(
            @Valid
            @RequestBody
            RestaurantSignupRequest request
    ) {

        OtpResponse response =
                restaurantService.signup(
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

    @PostMapping("/verify-signup-otp")
    public ResponseEntity<ApiResponse<OtpResponse>>
    verifySignupOtp(
            @Valid
            @RequestBody
            VerifySignupOtpRequest request
    ) {

        OtpResponse response =
                restaurantService
                        .verifySignupOtp(
                                request
                        );

        return ResponseEntity.ok(
                ApiResponse.<OtpResponse>builder()
                        .success(true)
                        .message(
                                "Restaurant registration completed"
                        )
                        .data(response)
                        .build()
        );
    }
}