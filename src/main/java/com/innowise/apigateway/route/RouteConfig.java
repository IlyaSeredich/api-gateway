package com.innowise.apigateway.route;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    @Value("${gateway.routes.auth-service.uri}")
    private String authServiceUri;

    @Value("${gateway.routes.user-service.uri}")
    private String userServiceUri;

    @Value("${gateway.routes.order-service.uri}")
    private String orderServiceUri;

    @Value("${gateway.routes.payment-service.uri}")
    private String paymentServiceUri;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r
                        .path("/api/auth/**")
                        .uri(authServiceUri))
                .route("user-service-users", r -> r
                        .path("/api/users/**")
                        .uri(userServiceUri))
                .route("user-service-cards", r -> r
                        .path("/api/cards/**")
                        .uri(userServiceUri))
                .route("order-service-orders", r -> r
                        .path("/api/orders/**")
                        .uri(orderServiceUri))
                .route("order-service-items", r -> r
                        .path("/api/items/**")
                        .uri(orderServiceUri))
                .route("payment-service-payments", r -> r
                        .path("/api/payments/**")
                        .uri(paymentServiceUri))
                .build();
    }
}