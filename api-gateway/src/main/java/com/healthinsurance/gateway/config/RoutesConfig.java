package com.healthinsurance.gateway.config;

import com.healthinsurance.gateway.filter.JwtValidationGatewayFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder, JwtValidationGatewayFilter filter) {
        return builder.routes()
                .route("auth-service", r -> r.path("/api/auth/**")
                        .uri("lb://auth-service"))
                .route("member-service", r -> r.path("/api/members/**")
                        .filters(f -> f.filter(filter.apply(new JwtValidationGatewayFilter.Config())))
                        .uri("lb://member-service"))
                .route("plan-service", r -> r.path("/api/plans/**")
                        .filters(f -> f.filter(filter.apply(new JwtValidationGatewayFilter.Config())))
                        .uri("lb://plan-service"))
                .route("eligibility-service", r -> r.path("/api/eligibility/**")
                        .filters(f -> f.filter(filter.apply(new JwtValidationGatewayFilter.Config())))
                        .uri("lb://eligibility-service"))
                .route("enrollment-service", r -> r.path("/api/enrollments/**")
                        .filters(f -> f.filter(filter.apply(new JwtValidationGatewayFilter.Config())))
                        .uri("lb://enrollment-service"))
                .route("claims-service", r -> r.path("/api/claims/**")
                        .filters(f -> f.filter(filter.apply(new JwtValidationGatewayFilter.Config())))
                        .uri("lb://claims-service"))
                .build();
    }
}
