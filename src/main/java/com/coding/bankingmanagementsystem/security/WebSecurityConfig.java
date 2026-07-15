package com.coding.bankingmanagementsystem.security;

import com.coding.bankingmanagementsystem.Enum.PermissionType;
import com.coding.bankingmanagementsystem.Enum.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import static com.coding.bankingmanagementsystem.Enum.PermissionType.*;
import static com.coding.bankingmanagementsystem.Enum.RoleType.*;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class WebSecurityConfig {
    private final JwtFilter jwtFilter;

    private HandlerExceptionResolver handlerExceptionResolver;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf( csrf -> csrf.disable())
                .sessionManagement( sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(  auth -> auth
                .requestMatchers("/bankUser/**").permitAll()
                        .requestMatchers("/admin/**").hasRole(ADMIN.name())
                        .requestMatchers(HttpMethod.DELETE, "admin/**")
                        .hasAnyAuthority(ROLE_REMOVE.name() ,ACCOUNT_CREATE.name())
                        .requestMatchers("/account/**").permitAll()
                        .requestMatchers("/customer/**").permitAll()
                        .requestMatchers("/transaction/**").permitAll()
                .anyRequest().authenticated()

             )
                .addFilterBefore(jwtFilter , UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exceptionHandlingConfigurer -> exceptionHandlingConfigurer.accessDeniedHandler((request, response, accessDeniedException) ->
                        handlerExceptionResolver.resolveException(request, response , null , accessDeniedException)))

        ;


        return httpSecurity.build();
    }

}
