package com.restaurant.MultipleRestaurantSystem.restaurant.dto.request;


import com.restaurant.MultipleRestaurantSystem.common.enums.RestaurantMode;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RestaurantSignupRequest {

    @NotBlank(message = "Restaurant name is required")
    private String restaurantName;

    @NotBlank(message = "Owner name is required")
    private String ownerName;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid phone number"
    )
    private String phone;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "GST number is required")
    private String gstNumber;

    private RestaurantMode restaurantMode;
}
