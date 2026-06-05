package com.restaurant.MultipleRestaurantSystem.restaurant.service;

import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;

public interface RestaurantApprovalService {

    OtpResponse approveRestaurant(
            Long restaurantId
    );

    OtpResponse rejectRestaurant(
            Long restaurantId
    );
}