package com.restaurant.MultipleRestaurantSystem.common.seed;


import com.restaurant.MultipleRestaurantSystem.common.config.SuperAdminProperties;
import com.restaurant.MultipleRestaurantSystem.common.enums.Role;
import com.restaurant.MultipleRestaurantSystem.common.enums.UserStatus;
import com.restaurant.MultipleRestaurantSystem.user.entity.User;
import com.restaurant.MultipleRestaurantSystem.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SuperAdminSeeder implements CommandLineRunner {

    private final SuperAdminProperties properties;

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {

        boolean superAdminExists =
                userRepository.existsByRole(Role.SUPER_ADMIN);

        if (superAdminExists) {
            return;
        }

        User superAdmin = User.builder()
                .name(properties.getName())
                .email(properties.getEmail())
                .phone(properties.getPhone())
                .role(Role.SUPER_ADMIN)
                .status(UserStatus.ACTIVE)
                .build();

        userRepository.save(superAdmin);

        System.out.println(
                "SUPER ADMIN CREATED SUCCESSFULLY"
        );
    }
}
