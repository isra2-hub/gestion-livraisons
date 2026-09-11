package com.fsb.projet1.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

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
            AuthenticationConfiguration config) throws Exception {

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

            // CSRF désactivé pour notre API
            .csrf(csrf -> csrf.disable())


            // ==========================================
            // JWT FILTER
            // ==========================================

            // Notre JwtFilter va lire:
            //
            // Authorization: Bearer <JWT>
            //
            // et identifier l'utilisateur.

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            )


            // ==========================================
            // AUTHORIZATION
            // ==========================================

            .authorizeHttpRequests(auth -> auth

                // Login et Register accessibles sans JWT
                .requestMatchers(
                        "/auth/register",
                        "/auth/login"
                ).permitAll()


                // Swagger accessible sans JWT
                .requestMatchers(
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                ).permitAll()


                // ADMIN
                .requestMatchers(
                        "/orders/*/assign-livreur/*"
                ).hasRole("ADMIN")

                .requestMatchers(
                        "/orders/history/**"
                ).hasRole("ADMIN")

                .requestMatchers(
                        "/admin/**"
                ).hasRole("ADMIN")


                // LIVREUR
                .requestMatchers(
                        "/orders/livreur-orders"
                ).hasRole("LIVREUR")

                .requestMatchers(
                        "/orders/*/update-status/*"
                ).hasRole("LIVREUR")


                // USER
                .requestMatchers(
                        "/orders/**"
                ).hasRole("USER")


                // Toute autre requête doit être authentifiée
                .anyRequest().authenticated()
            )


            // ==========================================
            // JWT = STATELESS
            // ==========================================

            // ❌ Pas de Session
            // ❌ Pas de JSESSIONID
            // ✅ Chaque requête utilise son JWT

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS
                    )
            );


        /*
        ==========================================
        ANCIEN CODE SESSION
        ==========================================

        On ne l'utilise plus avec JWT.

        .logout(logout -> logout
                .logoutUrl("/auth/logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
        );

        ==========================================
        */

        return http.build();
    }


    /*
    ==========================================
    ANCIEN CODE SESSION
    ==========================================

    On ne veut plus sauvegarder
    SecurityContext dans HTTP Session.

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    ==========================================
    */
}