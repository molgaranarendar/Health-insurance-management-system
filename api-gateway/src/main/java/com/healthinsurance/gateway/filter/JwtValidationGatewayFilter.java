package com.healthinsurance.gateway.filter;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class JwtValidationGatewayFilter extends AbstractGatewayFilterFactory<JwtValidationGatewayFilter.Config> {

    private final WebClient webClient;

    public JwtValidationGatewayFilter(@Value("${app.auth-service-url:http://localhost:8081}") String authServiceUrl) {
        super(Config.class);
        this.webClient = WebClient.builder().baseUrl(authServiceUrl).build();
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
                return exchange.getResponse().writeWith(Mono.just(
                        exchange.getResponse().bufferFactory().wrap("{\"message\":\"Missing or invalid Authorization header\"}".getBytes())
                ));
            }

            return webClient.get()
                    .uri("/api/auth/validate")
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .flatMap(result -> {
                        Object valid = result.get("valid");
                        if (!(valid instanceof Boolean) || !((Boolean) valid)) {
                            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                            return exchange.getResponse().setComplete();
                        }
                        String username = String.valueOf(result.get("username"));
                        String role = String.valueOf(result.get("role"));
                        return chain.filter(exchange.mutate().request(
                                exchange.getRequest().mutate()
                                        .header("X-Auth-User", username)
                                        .header("X-Auth-Role", role)
                                        .build()
                        ).build());
                    })
                    .onErrorResume(ex -> {
                        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                        return exchange.getResponse().setComplete();
                    });
        };
    }

    public static class Config {}
}
