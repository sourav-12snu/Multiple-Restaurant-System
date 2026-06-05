package com.restaurant.MultipleRestaurantSystem.auth.service;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.user.dto.request.CustomerSignupRequest;

public interface CustomerRegistrationService {

    OtpResponse signup(
            CustomerSignupRequest request
    );

    JwtResponse verifySignupOtp(
            VerifySignupOtpRequest request
    );
}