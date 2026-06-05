package com.restaurant.MultipleRestaurantSystem.common.config;



import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "app.super-admin")
public class SuperAdminProperties {

    private String name;

    private String email;

    private String phone;
}
