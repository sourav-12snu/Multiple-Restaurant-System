package com.restaurant.MultipleRestaurantSystem.user.service.impl;

import com.restaurant.MultipleRestaurantSystem.user.entity.User;
import com.restaurant.MultipleRestaurantSystem.user.repository.UserRepository;
import com.restaurant.MultipleRestaurantSystem.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
