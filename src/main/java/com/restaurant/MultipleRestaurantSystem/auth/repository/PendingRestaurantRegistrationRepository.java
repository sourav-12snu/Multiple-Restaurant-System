package com.restaurant.MultipleRestaurantSystem.auth.repository;

import com.restaurant.MultipleRestaurantSystem.auth.entity.PendingRestaurantRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PendingRestaurantRegistrationRepository
        extends JpaRepository<PendingRestaurantRegistration, Long> {

    Optional<PendingRestaurantRegistration> findByEmail(
            String email
    );

    boolean existsByEmail(String email);

    void deleteByEmail(String email);

    void deleteByExpiryTimeBefore(
            LocalDateTime time
    );
}