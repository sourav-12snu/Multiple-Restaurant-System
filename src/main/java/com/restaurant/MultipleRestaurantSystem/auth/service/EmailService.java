package com.restaurant.MultipleRestaurantSystem.auth.service;

public interface EmailService {

    void sendOtp(String email, String otp);
}