package com.plantscommunity.plants_backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "frequency.limit")
public class FrequencyLimitConfig {
    
    /**
     * 最大请求次数
     */
    private int maxRequests = 10000;
    
    /**
     * 时间窗口（秒）
     */
    private int timeWindow = 3600;
    
    /**
     * 是否启用频率限制
     */
    private boolean enabled = true;
    
    // Getters and Setters
    
    public int getMaxRequests() {
        return maxRequests;
    }
    
    public void setMaxRequests(int maxRequests) {
        this.maxRequests = maxRequests;
    }
    
    public int getTimeWindow() {
        return timeWindow;
    }
    
    public void setTimeWindow(int timeWindow) {
        this.timeWindow = timeWindow;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}