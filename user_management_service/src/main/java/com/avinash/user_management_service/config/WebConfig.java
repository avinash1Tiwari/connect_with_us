package com.avinash.user_management_service.config;

import com.avinash.user_management_service.filters.JwtAuthFilter;
import com.avinash.user_management_service.handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.avinash.user_management_service.enums.Permission.*;
import static com.avinash.user_management_service.enums.Role.ADMIN;
import static com.avinash.user_management_service.enums.Role.CREATOR;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    private static final String[] publicRoutes = {
            "/error", "/public/**", "/auth/**", "/home.html"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                // 1️⃣ Authorize requests
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(publicRoutes).permitAll()                     // Public endpoints
                        .requestMatchers(HttpMethod.GET, "/posts/**").permitAll()      // Everyone can read posts
                        .requestMatchers(HttpMethod.POST, "/posts/**")
                        .hasAnyRole(ADMIN.name(), CREATOR.name())                  // Only admin/creator roles
                        .requestMatchers(HttpMethod.POST, "/posts/**")
                        .hasAnyAuthority(POST_CREATE.name())                      // Only users with POST_CREATE authority
                        .requestMatchers(HttpMethod.DELETE, "/posts/**")
                        .hasAuthority(POST_DELETE.name())
                        .requestMatchers(HttpMethod.PUT, "/posts/**")
                        .hasAuthority(POST_UPDATE.name())
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable())                                           // Disable CSRF for APIs
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class) // Add JWT filter
                .oauth2Login(oauth2 -> oauth2
                        .failureUrl("/login?error=true")
                        .successHandler(oAuth2SuccessHandler)
                );

        return httpSecurity.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
