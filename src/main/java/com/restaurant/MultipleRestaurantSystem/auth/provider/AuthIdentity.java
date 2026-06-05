package com.restaurant.MultipleRestaurantSystem.auth.provider;

import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthIdentity {

    private Long id;

    private String email;

    private Role role;

    private boolean active;
}