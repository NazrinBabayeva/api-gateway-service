package com.example.apigateway.config;

import com.example.apigateway.security.RoleAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class GatewayConfig {

    private final RoleAuthFilter roleAuthFilter;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {

        return builder.routes()


                .route("auth-service", r -> r.path("/api/auth/**")
                        .uri("http://localhost:8083"))


                .route("product-ms", r -> r.path("/v1/products/**")
                        .filters(f -> f.filter(roleAuthFilter.apply(config(
                                List.of("ADMIN", "CUSTOMER"),
                                List.of("GET", "POST", "PUT", "DELETE")
                        ))))
                        .uri("http://localhost:8082"))


                .route("announcement-ms", r -> r.path("/v1/announcements/**")
                        .filters(f -> f.filter(roleAuthFilter.apply(config(
                                List.of("ADMIN", "CUSTOMER"),
                                List.of("GET")
                        ))))
                        .uri("http://localhost:8086"))


                .route("announcement-admin-ms", r -> r.path("/v1/announcements/**")
                        .filters(f -> f.filter(roleAuthFilter.apply(config(
                                List.of("ADMIN"),
                                List.of("POST", "PUT", "DELETE")
                        ))))
                        .uri("http://localhost:8086"))


                .route("order-ms", r -> r.path("/v1/orders/**")
                        .filters(f -> f.filter(roleAuthFilter.apply(config(
                                List.of("ADMIN", "CUSTOMER"),
                                List.of("GET", "POST")
                        ))))
                        .uri("http://localhost:8081"))

                .route("payment-ms", r -> r.path("/v1/payments/**")
                        .filters(f -> f.filter(roleAuthFilter.apply(config(
                                List.of("CUSTOMER"),
                                List.of("POST")
                        ))))
                        .uri("http://localhost:8088"))

                .build();
    }
    private RoleAuthFilter.Config config(List<String> roles, List<String> methods) {
        RoleAuthFilter.Config c = new RoleAuthFilter.Config();
        c.roles = roles;
        c.methods = methods;
        return c;
    }
}