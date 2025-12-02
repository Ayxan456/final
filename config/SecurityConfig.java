package com.example.finalshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration 
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;  // JWT ni yoxlayir
    private final UserDetailsService userDetailsService;  

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                // CSRF i  baglayiriq

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth", "/api/clients", "/api/contact").permitAll()
                        // Bu giriş hamıya açıqdır

                       
                        .anyRequest().authenticated()
                        //giriş tələb olunur

                )
                .userDetailsService(userDetailsService)
                // Login zamanı istifadəçini tapmaq üçün CustomUserDetailsService istifadə olunur

                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                // Hər request-dən əvvəl JWT tokeni yoxlayan filter-i yerləşdiririk

                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Sessiya yaratmırıq — JWT stateless işləyir

                .build();
        // Security konfiqurasiyasını tamamla

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
        // Şifrələri yoxlamaq  üçün BCryptpassorddan istifadə olunur
    }
}
