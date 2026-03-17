package com.simpleorder.gateway_service.Security;

import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Component
public class AuthenticationFilterGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthenticationFilterGatewayFilterFactory.Config> {

    @Autowired
    private RouteValidator validator;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthenticationFilterGatewayFilterFactory() {
        super(AuthenticationFilterGatewayFilterFactory.Config.class);
    }

    public static class Config { }

    @Override
    public GatewayFilter apply(AuthenticationFilterGatewayFilterFactory.Config config) {
        return ((exchange, chain) -> {
            // 1. Check if the route is secured
            if (validator.isSecured.test(exchange.getRequest())) {
                // 2. Check if header contains a token
                if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                    throw new RuntimeException("Missing Authorization Header");
                }

                String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
                if (authHeader != null && authHeader.startsWith("Bearer ")) {
                    authHeader = authHeader.substring(7);
                }

                try {
                    // 3. Validate Token
                    jwtUtil.validateToken(authHeader);
                    Claims claims=jwtUtil.getAllClaims(authHeader);
                    String roles=claims.get("role", String.class);
                    String username= jwtUtil.extractUsername(authHeader);
                    ServerWebExchange modifiedExchange = exchange.mutate()
                            .request(r -> r.header("loggedInUser", username)
                                    .header("X-User-Roles", roles))
                            .build();
                    return chain.filter(modifiedExchange);

                } catch (Exception e) {
                    throw new RuntimeException("Unauthorized access to application");
                }
            }
            return chain.filter(exchange);
        });
    }
}