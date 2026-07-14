package com.coding.bankingmanagementsystem.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {
    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf( csrf -> csrf.disable())
                .sessionManagement( sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(  auth -> auth
                .requestMatchers("/bankUser/**").permitAll()
                        .requestMatchers("/admin/**").permitAll()
                        .requestMatchers("/account/**").permitAll()
                        .requestMatchers("/customer/**").permitAll()
                        .requestMatchers("/transaction/**").permitAll()
                .anyRequest().authenticated()

             )
                .addFilterBefore(jwtFilter , UsernamePasswordAuthenticationFilter.class)


        ;


        return httpSecurity.build();
    }

}
