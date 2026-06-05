package com.restaurant.MultipleRestaurantSystem.auth.scheduler;

import com.restaurant.MultipleRestaurantSystem.auth.repository.PendingCustomerRegistrationRepository;
import com.restaurant.MultipleRestaurantSystem.auth.repository.PendingRestaurantRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class PendingRegistrationCleanupJob {

    private final PendingCustomerRegistrationRepository
            pendingCustomerRepository;

    private final PendingRestaurantRegistrationRepository
            pendingRestaurantRepository;

    @Scheduled(
            fixedRate = 60000
    ) // every 1 minute
    public void cleanupExpiredOtp() {

        pendingCustomerRepository
                .deleteByExpiryTimeBefore(
                        LocalDateTime.now()
                );

        pendingRestaurantRepository
                .deleteByExpiryTimeBefore(
                        LocalDateTime.now()
                );
    }
}