package com.restaurant.MultipleRestaurantSystem.auth.provider;

import java.util.Optional;

public interface IdentityProvider {

    Optional<AuthIdentity> findByEmail(
            String email
    );
}