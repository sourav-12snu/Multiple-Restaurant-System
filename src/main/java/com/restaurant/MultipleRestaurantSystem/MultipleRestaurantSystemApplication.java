package com.restaurant.MultipleRestaurantSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class MultipleRestaurantSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultipleRestaurantSystemApplication.class, args);
	}

}
