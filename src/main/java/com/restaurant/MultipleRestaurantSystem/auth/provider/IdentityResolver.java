package com.restaurant.MultipleRestaurantSystem.auth.provider;

import com.restaurant.MultipleRestaurantSystem.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class IdentityResolver {

    private final List<IdentityProvider>
            identityProviders;

    public AuthIdentity findIdentity(
            String email
    ) {

        return identityProviders
                .stream()
                .map(
                        provider ->
                                provider.findByEmail(
                                        email
                                )
                )
                .filter(Optional::isPresent)
                .map(Optional::get)
                .findFirst()
                .orElseThrow(
                        () ->
                                new ResourceNotFoundException(
                                        "User not found"
                                )
                );
    }
}