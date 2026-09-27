package com.cms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;
    private final CustomAuthenticationEntryPoint
    customAuthenticationEntryPoint;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            CustomAccessDeniedHandler customAccessDeniedHandler,
            CustomAuthenticationEntryPoint customAuthenticationEntryPoint) {

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.customAccessDeniedHandler = customAccessDeniedHandler;
        this.customAuthenticationEntryPoint =
                customAuthenticationEntryPoint;
    
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            // CSRF disable
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .exceptionHandling(exception ->
            exception
                .accessDeniedHandler(
                    customAccessDeniedHandler
                )
                .authenticationEntryPoint(
                    customAuthenticationEntryPoint
                )
        )

            // Authorization
            .authorizeHttpRequests(auth -> auth

            	    .requestMatchers(
            	        "/swagger-ui/**",
            	        "/swagger-ui.html",
            	        "/v3/api-docs/**"
            	    ).permitAll()

            	    .requestMatchers("/api/auth/**").permitAll()

            	    .requestMatchers(
            	        HttpMethod.GET,
            	        "/api/contracts/**"
            	    ).hasAnyRole("USER", "ADMIN")

            	    .requestMatchers(
            	        HttpMethod.POST,
            	        "/api/contracts/**"
            	    ).hasRole("ADMIN")

            	    .requestMatchers(
            	        HttpMethod.PUT,
            	        "/api/contracts/**"
            	    ).hasRole("ADMIN")

            	    .requestMatchers(
            	        HttpMethod.DELETE,
            	        "/api/contracts/**"
            	    ).hasRole("ADMIN")

            	    .anyRequest().authenticated()
            	)
            
            // JWT Filter
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}