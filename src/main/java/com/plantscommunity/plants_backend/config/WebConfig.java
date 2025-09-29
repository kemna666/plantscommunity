package com.plantscommunity.plants_backend.config;

import com.plantscommunity.plants_backend.interceptor.FrequencyLimitInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.Resource;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Resource
    private FrequencyLimitInterceptor frequencyLimitInterceptor;
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册频率限制拦截器，应用于所有API请求
        registry.addInterceptor(frequencyLimitInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/health"); // 排除健康检查接口
    }
}