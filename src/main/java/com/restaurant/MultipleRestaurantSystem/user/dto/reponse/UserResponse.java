package com.restaurant.MultipleRestaurantSystem.user.dto.reponse;

import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import com.restaurant.MultipleRestaurantSystem.common.enums.UserStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private Role role;

    private UserStatus status;
}
