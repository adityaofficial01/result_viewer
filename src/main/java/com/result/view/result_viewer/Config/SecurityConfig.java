package com.result.view.result_viewer.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(httpRequest -> {
            httpRequest.requestMatchers("/students/add").authenticated();
            httpRequest.requestMatchers("/admin/add_result").authenticated();
            httpRequest.anyRequest().permitAll();
        }).formLogin(Customizer.withDefaults());
        DefaultSecurityFilterChain build = http.build();
        return build;
    }
}
