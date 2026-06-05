package com.restaurant.MultipleRestaurantSystem.auth.entity;

import com.restaurant.MultipleRestaurantSystem.common.entity.BaseEntity;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantMode;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pending_restaurant_registrations")
public class PendingRestaurantRegistration extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String restaurantName;

    private String ownerName;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    private String address;

    private String gstNumber;

    @Enumerated(EnumType.STRING)
    private RestaurantMode restaurantMode;

    private String otp;

    private LocalDateTime expiryTime;

    private Boolean verified;
}