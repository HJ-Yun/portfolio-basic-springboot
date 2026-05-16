package com.myfirstjob.portfoliobasicspringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
                .authorizeHttpRequests(auth -> auth
                        //Set authorize without login
                        .requestMatchers("/css/**","/js/**","/images/**").permitAll()
                        .requestMatchers("/","/main","/moguri/**").permitAll()
                        //Set authorize about other pages (need login)
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login").permitAll()
                );

        return http.build();
    }
}
