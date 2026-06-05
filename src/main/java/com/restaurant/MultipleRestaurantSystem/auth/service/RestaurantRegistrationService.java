package com.restaurant.MultipleRestaurantSystem.auth.service;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.restaurant.dto.request.RestaurantSignupRequest;

public interface RestaurantRegistrationService {

    OtpResponse signup(
            RestaurantSignupRequest request
    );

    OtpResponse verifySignupOtp(
            VerifySignupOtpRequest request
    );
}