package com.restaurant.MultipleRestaurantSystem.restaurant.mapper;

import com.restaurant.MultipleRestaurantSystem.config.CentralMapperConfig;
import com.restaurant.MultipleRestaurantSystem.restaurant.dto.request.RestaurantSignupRequest;
import com.restaurant.MultipleRestaurantSystem.restaurant.dto.response.RestaurantResponse;
import com.restaurant.MultipleRestaurantSystem.restaurant.entity.Restaurant;
import org.mapstruct.Mapper;

@Mapper(
        config = CentralMapperConfig.class
)
public interface RestaurantMapper {

    Restaurant toEntity(RestaurantSignupRequest request);

    RestaurantResponse toResponse(Restaurant restaurant);
}