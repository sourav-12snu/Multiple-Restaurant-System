package com.restaurant.MultipleRestaurantSystem.restaurant.dto.response;


import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantMode;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RestaurantResponse {

    private Long id;

    private String restaurantName;

    private String ownerName;

    private String email;

    private String phone;

    private String address;

    private String gstNumber;

    private RestaurantStatus status;

    private RestaurantMode restaurantMode;
}
