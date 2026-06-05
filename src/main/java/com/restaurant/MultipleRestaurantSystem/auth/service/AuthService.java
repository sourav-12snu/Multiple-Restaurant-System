package com.restaurant.MultipleRestaurantSystem.auth.service;

import com.restaurant.MultipleRestaurantSystem.auth.dto.request.SendOtpRequest;

import com.restaurant.MultipleRestaurantSystem.common.dto.VerifySignupOtpRequest;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.JwtResponse;
import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;

public interface AuthService {

    OtpResponse sendOtp(
            SendOtpRequest request
    );

    JwtResponse verifyOtp(
            VerifySignupOtpRequest request
    );


}