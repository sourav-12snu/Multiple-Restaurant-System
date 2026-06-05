package com.restaurant.MultipleRestaurantSystem.auth.repository;

import com.restaurant.MultipleRestaurantSystem.auth.entity.PendingCustomerRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PendingCustomerRegistrationRepository
        extends JpaRepository<PendingCustomerRegistration, Long> {

    Optional<PendingCustomerRegistration> findByEmail(
            String email
    );

    boolean existsByEmail(String email);

    void deleteByEmail(String email);

    void deleteByExpiryTimeBefore(
            LocalDateTime time
    );
}