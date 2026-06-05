package com.restaurant.MultipleRestaurantSystem.restaurant.provider;

import com.restaurant.MultipleRestaurantSystem.auth.provider.AuthIdentity;
import com.restaurant.MultipleRestaurantSystem.auth.provider.IdentityProvider;
import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import com.restaurant.MultipleRestaurantSystem.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RestaurantIdentityProvider
        implements IdentityProvider {

    private final RestaurantRepository
            restaurantRepository;

    @Override
    public Optional<AuthIdentity> findByEmail(
            String email
    ) {

        return restaurantRepository
                .findByEmail(email)
                .map(restaurant ->
                        AuthIdentity.builder()
                                .id(restaurant.getId())
                                .email(
                                        restaurant.getEmail()
                                )
                                .role(
                                        Role.RESTAURANT_OWNER
                                )
                                .active(
                                        restaurant.getStatus()
                                                == RestaurantStatus.ACTIVE
                                )
                                .build()
                );
    }
}