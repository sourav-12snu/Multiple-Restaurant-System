package com.restaurant.MultipleRestaurantSystem.user.service;

import com.restaurant.MultipleRestaurantSystem.user.entity.User;

import java.util.Optional;

public interface UserService {

    Optional<User> findByEmail(String email);
}
