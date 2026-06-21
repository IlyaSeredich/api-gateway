package com.innowise.apigateway.route;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", predicateSpec -> predicateSpec
                        .path("/api/auth/**")
                        .uri("http://localhost:8082"))
                .route("user-service-users", predicateSpec -> predicateSpec
                        .path("/api/users/**")
                        .uri("http://localhost:8081"))
                .route("user-service-cards", predicateSpec -> predicateSpec
                        .path("/api/cards/**")
                        .uri("http://localhost:8081"))
                .route("order-service-orders", predicateSpec -> predicateSpec
                        .path("/api/orders/**")
                        .uri("http://localhost:8083"))
                .route("order-service-items", predicateSpec -> predicateSpec
                        .path("/api/items/**")
                        .uri("http://localhost:8083"))

                .build();
    }
}
