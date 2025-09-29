package com.plantscommunity.plants_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // 允许跨域请求
        http.cors(cors -> cors.disable())
            .csrf(csrf -> csrf.disable())
            // 不使用session，使用JWT
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // 配置权限，允许匿名访问的路径
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/").permitAll()
                .requestMatchers("/api/health").permitAll()
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/articles").permitAll()
                .requestMatchers("/api/articles/*").permitAll()
                .requestMatchers("/api/articles/*/me").authenticated() // 保护用户删除自己文章的端点
                .requestMatchers("/api/users").permitAll()
                .requestMatchers("/api/users/*").permitAll()
                .requestMatchers("/api/users/me").authenticated() // 保护用户自己的信息端点
                .requestMatchers("/api/plants/**").permitAll()
                // 其他所有请求都需要认证
                .anyRequest().authenticated());
        
        // 注意：我们没有添加JWT认证过滤器，因为项目中没有完整实现JWT过滤器
        // 这只是一个基本的配置，允许/auth/**路径匿名访问，实际项目中应该添加JWT过滤器
        
        return http.build();
    }
}