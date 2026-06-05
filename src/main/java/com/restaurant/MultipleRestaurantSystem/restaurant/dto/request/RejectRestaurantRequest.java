package com.restaurant.MultipleRestaurantSystem.restaurant.dto.request;

import lombok.Data;

@Data
public class RejectRestaurantRequest {

    private Long restaurantId;

    private String reason;
}
