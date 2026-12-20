package com.travauxPratiques.CourseTp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())          // on désactive CSRF pour les tests POST
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**").permitAll()  // on autorise toutes les routes /api
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}