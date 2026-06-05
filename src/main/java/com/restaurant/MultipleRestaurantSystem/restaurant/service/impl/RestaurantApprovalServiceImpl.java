package com.restaurant.MultipleRestaurantSystem.restaurant.service.impl;

import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import com.restaurant.MultipleRestaurantSystem.exception.ResourceNotFoundException;
import com.restaurant.MultipleRestaurantSystem.restaurant.entity.Restaurant;
import com.restaurant.MultipleRestaurantSystem.restaurant.repository.RestaurantRepository;
import com.restaurant.MultipleRestaurantSystem.restaurant.service.RestaurantApprovalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RestaurantApprovalServiceImpl
        implements RestaurantApprovalService {

    private final RestaurantRepository
            restaurantRepository;

    @Override
    public OtpResponse approveRestaurant(
            Long restaurantId
    ) {

        Restaurant restaurant =
                restaurantRepository
                        .findById(
                                restaurantId
                        )
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Restaurant not found"
                                        )
                        );

        restaurant.setStatus(
                RestaurantStatus.ACTIVE
        );

        restaurantRepository.save(
                restaurant
        );

        return OtpResponse.builder()
                .message(
                        "Restaurant approved successfully"
                )
                .build();
    }

    @Override
    public OtpResponse rejectRestaurant(
            Long restaurantId
    ) {

        Restaurant restaurant =
                restaurantRepository
                        .findById(
                                restaurantId
                        )
                        .orElseThrow(
                                () ->
                                        new ResourceNotFoundException(
                                                "Restaurant not found"
                                        )
                        );

        restaurant.setStatus(
                RestaurantStatus.REJECTED
        );

        restaurantRepository.save(
                restaurant
        );

        return OtpResponse.builder()
                .message(
                        "Restaurant rejected successfully"
                )
                .build();
    }
}