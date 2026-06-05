package com.restaurant.MultipleRestaurantSystem.user.provider;

import com.restaurant.MultipleRestaurantSystem.auth.provider.AuthIdentity;
import com.restaurant.MultipleRestaurantSystem.auth.provider.IdentityProvider;
import com.restaurant.MultipleRestaurantSystem.common.enums.UserStatus;
import com.restaurant.MultipleRestaurantSystem.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserIdentityProvider
        implements IdentityProvider {

    private final UserRepository userRepository;

    @Override
    public Optional<AuthIdentity> findByEmail(
            String email
    ) {

        return userRepository
                .findByEmail(email)
                .map(user ->
                        AuthIdentity.builder()
                                .id(user.getId())
                                .email(user.getEmail())
                                .role(user.getRole())
                                .active(
                                        user.getStatus() == UserStatus.ACTIVE
                                )
                                .build()
                );
    }
}