package com.restaurant.MultipleRestaurantSystem.user.repository;

import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import com.restaurant.MultipleRestaurantSystem.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


    public interface UserRepository extends JpaRepository<User, Long> {

        Optional<User> findByEmail(String email);

        Optional<User> findByPhone(String phone);

        boolean existsByEmail(String email);

        boolean existsByPhone(String phone);

        boolean existsByRole(Role role);
    }

