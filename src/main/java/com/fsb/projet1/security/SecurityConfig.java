package com.fsb.projet1.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    // ==========================================
    // CORS
    // ==========================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of("http://localhost:4200")
        );

        configuration.setAllowedMethods(
                List.of(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "OPTIONS"
                )
        );

        configuration.setAllowedHeaders(
                List.of("*")
        );

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration
        );

        return source;
    }


    // ==========================================
    // PASSWORD ENCODER
    // ==========================================

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }


    // ==========================================
    // AUTHENTICATION PROVIDER
    // ==========================================

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }


    // ==========================================
    // AUTHENTICATION MANAGER
    // ==========================================

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }


    // ==========================================
    // SECURITY FILTER CHAIN
    // ==========================================

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtFilter jwtFilter)
            throws Exception {

        http

            // ==========================================
            // CSRF
            // ==========================================

            .csrf(csrf -> csrf.disable())


            // ==========================================
            // CORS
            // ==========================================

            .cors(Customizer.withDefaults())


            // ==========================================
            // JWT FILTER
            // ==========================================

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            )


            // ==========================================
            // AUTHORIZATION
            // ==========================================

            .authorizeHttpRequests(auth -> auth


                    // ==========================================
                    // OPTIONS
                    // ==========================================

                    .requestMatchers(
                            HttpMethod.OPTIONS,
                            "/**"
                    ).permitAll()


                    // ==========================================
                    // AUTH
                    // ==========================================

                    .requestMatchers(
                            "/auth/login",
                            "/auth/register",
                            "/auth/forgot-password",
                            "/auth/reset-password"
                    ).permitAll()


                    // ==========================================
                    // SWAGGER
                    // ==========================================

                    .requestMatchers(
                            "/swagger-ui/**",
                            "/v3/api-docs/**"
                    ).permitAll()


                    // ==========================================
                    // ADMIN USERS
                    // ==========================================

                    .requestMatchers(
                            "/users/clients"
                    ).hasRole("ADMIN")

                    .requestMatchers(
                            "/users/livreurs"
                    ).hasRole("ADMIN")


                    // ==========================================
                    // ADMIN ORDERS
                    // ==========================================

                    .requestMatchers(
                            HttpMethod.PUT,
                            "/orders/*/assign-livreur/*"
                    ).hasRole("ADMIN")

                    .requestMatchers(
                            "/orders/history/**"
                    ).hasRole("ADMIN")

                    .requestMatchers(
                            "/admin/**"
                    ).hasRole("ADMIN")


                    // ==========================================
                    // LIVREUR
                    // ==========================================

                    .requestMatchers(
                            "/orders/livreur-orders"
                    ).hasRole("LIVREUR")

                    .requestMatchers(
                            HttpMethod.PUT,
                            "/orders/*/update-status/*"
                    ).hasRole("LIVREUR")

.requestMatchers("/chatbot/**").permitAll()
                    // ==========================================
                    // GET ONE ORDER
                    // ADMIN + USER
                    // ==========================================
.requestMatchers(
    HttpMethod.PUT,
    "/orders/*/confirm"
).hasRole("USER")
                    .requestMatchers(
                            HttpMethod.GET,
                            "/orders/*"
                    ).hasAnyRole("ADMIN", "USER")


                    // ==========================================
                    // USER ORDERS
                    // ==========================================
.requestMatchers("/notifications/**").authenticated()
                    .requestMatchers(
                            "/orders/**"
                    ).hasAnyRole("USER", "ADMIN")
.requestMatchers("/wallet/**").hasRole("LIVREUR")
.requestMatchers("/payements/**")
                    // ==========================================
                    // RESTEP
                    // ==========================================

                    .authenticated()
            .anyRequest().authenticated()
                )


            // ==========================================
            // STATELESS
            // ==========================================

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS
                    )
            );


        return http.build();
    }
}