package com.lcwd.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean // <-- 1. Add the @Bean annotation
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        // 2. Use the new Lambda DSL for configuration
        http
                .authorizeExchange(exchange -> exchange
                        .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(Customizer.withDefaults()) // Use default JWT validation
                );

        // 3. Disable CSRF for stateless APIs
        http.csrf(ServerHttpSecurity.CsrfSpec::disable);

        return http.build();
    }
}
