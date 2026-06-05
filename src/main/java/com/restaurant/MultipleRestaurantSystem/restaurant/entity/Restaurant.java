package com.restaurant.MultipleRestaurantSystem.restaurant.entity;


import com.restaurant.MultipleRestaurantSystem.common.entity.BaseEntity;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantMode;
import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "restaurants",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = "gst_number")
        }
)
public class Restaurant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String restaurantName;;

    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false)
    private String email;

    private String phone;

    private String address;

    @Column(name = "gst_number")
    private String gstNumber;

    @Enumerated(EnumType.STRING)
    private RestaurantStatus status;

    @Enumerated(EnumType.STRING)
    private RestaurantMode restaurantMode;
}
