/* package com.restaurant.system.restaurant_system.Security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()) // Disable CSRF if needed
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/Staff/login").permitAll() // Allow login endpoint
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
*/