package com.restaurant.MultipleRestaurantSystem.auth.service.impl;

import com.restaurant.MultipleRestaurantSystem.auth.service.OtpService;
import com.restaurant.MultipleRestaurantSystem.common.util.OtpUtil;
import org.springframework.stereotype.Service;

@Service
public class OtpServiceImpl implements OtpService {

    @Override
    public String generateOtp() {
        return OtpUtil.generateOtp();
    }
}