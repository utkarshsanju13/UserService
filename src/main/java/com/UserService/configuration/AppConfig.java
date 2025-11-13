package com.UserService.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AppConfig {

    @Bean
    public BCryptPasswordEncoder getByCryptPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  // disable CSRF for simplicity
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/user/signin").permitAll() // <-- allow without auth
//                        .anyRequest().authenticated()
                                .anyRequest().permitAll()
                );

        return http.build();
    }


}
