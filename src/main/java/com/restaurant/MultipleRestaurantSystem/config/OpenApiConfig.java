package com.restaurant.MultipleRestaurantSystem.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI restaurantOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Multi Restaurant Management System")
                                .version("1.0")
                                .description("Multi Restaurant Management API")
                );
    }
}
