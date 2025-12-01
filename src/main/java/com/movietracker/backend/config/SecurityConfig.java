package com.movietracker.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())               // Desativa CSRF
                .cors(cors -> {}) // IBNDICA AO SPRING PARA UISAR O CorsConfig.java
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()               // Libera todas as rotas
                )
                .formLogin(login -> login.disable())        // Desativa tela de login
                .httpBasic(basic -> basic.disable());       // Desativa autenticação básica
        return http.build();
    }

    // ✅ Bean necessário para o UserService usar o BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
