package com.example.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}
	@Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-services", r -> r.path("/users/**")
                        .uri("http://localhost:1010"))
                .route("course-service", r -> r.path("/courses/**")
                        .uri("http://localhost:2020"))
                .route("classroom-service", r -> r.path("/classrooms/**")
                        .uri("http://localhost:3030"))
                .route("assesment-service", r -> r.path("/assessments/**")
                        .uri("http://localhost:4040"))
                .route("notification-service", r -> r.path("/notifications/**")
                        .uri("http://localhost:5050"))
                
                .build();
    }

}
