package com.example.apigateway.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;

//@Configuration
public class RateLimitConfig {

//    private final SecretKey secretKey;
//
//    public RateLimitConfig(@Value("${jwt.secret}") String secret) {
//        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
//    }
//
//    // IP based limiter
//    @Bean
//    @Primary
//    public KeyResolver ipKeyResolver() {
//        return exchange -> Mono.just(
//                exchange.getRequest()
//                        .getRemoteAddress()
//                        .getAddress()
//                        .getHostAddress()
//        );
//    }

    // USER based limiter (JWT subject)
//    @Bean
//    public KeyResolver userKeyResolver() {
//        return exchange -> {
//            String authHeader = exchange.getRequest()
//                    .getHeaders()
//                    .getFirst("Authorization");
//
//            String userId = extractUserId(authHeader);
//
//            return Mono.just(userId != null ? userId : "anonymous");
//        };
//    }

//    private String extractUserId(String token) {
//        try {
//            if (token == null || !token.startsWith("Bearer ")) {
//                return null;
//            }
//
//            token = token.substring(7);
//
//            Claims claims = Jwts.parserBuilder()
//                    .setSigningKey(secretKey)
//                    .build()
//                    .parseClaimsJws(token)
//                    .getBody();
//
//            return claims.getSubject();
//        } catch (Exception e) {
//            return null;
//        }
//    }
}