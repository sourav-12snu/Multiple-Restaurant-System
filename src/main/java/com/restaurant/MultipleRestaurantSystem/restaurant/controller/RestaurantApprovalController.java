package com.restaurant.MultipleRestaurantSystem.restaurant.controller;

import com.restaurant.MultipleRestaurantSystem.auth.dto.response.OtpResponse;
import com.restaurant.MultipleRestaurantSystem.common.dto.ApiResponse;
import com.restaurant.MultipleRestaurantSystem.restaurant.service.RestaurantApprovalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurants")
@RequiredArgsConstructor
public class RestaurantApprovalController {

    private final RestaurantApprovalService
            restaurantApprovalService;

    @PutMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<OtpResponse>>
    approveRestaurant(
            @PathVariable Long id
    ) {

        OtpResponse response =
                restaurantApprovalService
                        .approveRestaurant(id);

        return ResponseEntity.ok(
                ApiResponse.<OtpResponse>builder()
                        .success(true)
                        .message(
                                "Restaurant approved"
                        )
                        .data(response)
                        .build()
        );
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<OtpResponse>>
    rejectRestaurant(
            @PathVariable Long id
    ) {

        OtpResponse response =
                restaurantApprovalService
                        .rejectRestaurant(id);

        return ResponseEntity.ok(
                ApiResponse.<OtpResponse>builder()
                        .success(true)
                        .message(
                                "Restaurant rejected"
                        )
                        .data(response)
                        .build()
        );
    }
}