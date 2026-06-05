package com.restaurant.MultipleRestaurantSystem.restaurant.repository;

import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import com.restaurant.MultipleRestaurantSystem.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository
        extends JpaRepository<Restaurant, Long> {

    Optional<Restaurant> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByGstNumber(String gstNumber);

    List<Restaurant> findByStatus(RestaurantStatus status);
}
