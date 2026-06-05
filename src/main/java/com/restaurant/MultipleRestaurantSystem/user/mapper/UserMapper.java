package com.restaurant.MultipleRestaurantSystem.user.mapper;

import com.restaurant.MultipleRestaurantSystem.config.CentralMapperConfig;
import com.restaurant.MultipleRestaurantSystem.user.dto.reponse.UserResponse;
import com.restaurant.MultipleRestaurantSystem.user.dto.request.CreateAdminRequest;
import com.restaurant.MultipleRestaurantSystem.user.dto.request.CustomerSignupRequest;
import com.restaurant.MultipleRestaurantSystem.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(
        config = CentralMapperConfig.class
)
public interface UserMapper {

    User toEntity(CustomerSignupRequest request);

    User toEntity(CreateAdminRequest request);

    UserResponse toResponse(User user);
}