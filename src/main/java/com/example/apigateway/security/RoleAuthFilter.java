package com.example.apigateway.security;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleAuthFilter extends AbstractGatewayFilterFactory<RoleAuthFilter.Config> {

    private final JwtUtil jwtUtil;

    public static class Config {
        public List<String> roles;
        public List<String> methods;
    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {

            String method = exchange.getRequest()
                    .getMethod()
                    .name()
                    .toUpperCase();

            String authHeader = exchange.getRequest()
                    .getHeaders()
                    .getFirst("Authorization");

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return unauthorized(exchange);
            }

            String token = authHeader.substring(7);

            Claims claims;
            try {
                claims = jwtUtil.extractClaims(token);
            } catch (Exception e) {
                return unauthorized(exchange);
            }

            String role = claims.get("role", String.class);

            if (role == null) {
                return forbidden(exchange);
            }

            // 🔥 FIX 2: ROLE normalize (təhlükəsizlik üçün)
            role = role.toUpperCase();

            if (config.methods != null && !config.methods.contains(method)) {
                return forbidden(exchange);
            }

            if (config.roles != null && !config.roles.contains(role)) {
                return forbidden(exchange);
            }

            return chain.filter(exchange);
        };
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }

    private Mono<Void> forbidden(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
        return exchange.getResponse().setComplete();
    }
}