package com.restaurant.MultipleRestaurantSystem.auth.entity;

import com.restaurant.MultipleRestaurantSystem.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pending_customer_registrations")
public class PendingCustomerRegistration extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    private String otp;

    private LocalDateTime expiryTime;

    private Boolean verified;
}