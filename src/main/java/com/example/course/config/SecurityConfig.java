package com.example.course.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        // Desativa CSRF pois usamos API REST com tokens JWT
        http.csrf(csrf -> csrf.disable());
        
        // Configura autorização das rotas
        http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/h2-console/**").permitAll() // Libera o console do H2
            .anyRequest().permitAll() // Libera tudo temporariamente
        );
        
        // Libera os frames para o console do H2 funcionar corretamente no navegador
        http.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()));
        
        // Garante que a sessão seja STATELESS
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        
        return http.build();
    }
}