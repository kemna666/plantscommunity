package com.plantscommunity.plants_backend.interceptor;

import com.plantscommunity.plants_backend.config.FrequencyLimitConfig;
import com.plantscommunity.plants_backend.utils.Result;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class FrequencyLimitInterceptor implements HandlerInterceptor {
    
    private final FrequencyLimitConfig frequencyLimitConfig;
    
    // 使用内存存储来跟踪请求频率（在生产环境中建议使用Redis）
    private final ConcurrentHashMap<String, RequestInfo> requestMap = new ConcurrentHashMap<>();
    
    public FrequencyLimitInterceptor(FrequencyLimitConfig frequencyLimitConfig) {
        this.frequencyLimitConfig = frequencyLimitConfig;
    }
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 检查是否启用频率限制
        if (!frequencyLimitConfig.isEnabled()) {
            return true;
        }
        
        // 获取设备标识（可以根据需要修改获取方式）
        String deviceId = getDeviceId(request);
        
        // 获取请求路径作为请求类型标识
        String requestUri = request.getRequestURI();
        
        // 组合键值
        String key = deviceId + ":" + requestUri;
        
        // 清理过期的记录
        cleanupExpiredEntries();
        
        // 获取或创建请求信息
        RequestInfo requestInfo = requestMap.computeIfAbsent(key, k -> new RequestInfo());
        
        // 检查是否超过限制
        if (requestInfo.isOverLimit(frequencyLimitConfig.getMaxRequests())) {
            // 返回频率限制响应
            sendFrequencyLimitResponse(response);
            return false;
        }
        
        // 增加请求计数
        requestInfo.increment(frequencyLimitConfig.getTimeWindow());
        
        return true;
    }
    
    /**
     * 清理过期的记录
     */
    private void cleanupExpiredEntries() {
        long currentTime = System.currentTimeMillis();
        requestMap.entrySet().removeIf(entry -> 
            currentTime - entry.getValue().getFirstRequestTime() > frequencyLimitConfig.getTimeWindow() * 1000L);
    }
    
    /**
     * 获取设备标识
     */
    private String getDeviceId(HttpServletRequest request) {
        // 尝试从请求头获取设备ID
        String deviceId = request.getHeader("Device-ID");
        
        // 如果没有设备ID，则使用IP地址
        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = request.getRemoteAddr();
        }
        
        return deviceId;
    }
    
    /**
     * 发送频率限制响应
     */
    private void sendFrequencyLimitResponse(HttpServletResponse response) throws IOException {
        response.setStatus(429); // SC_TOO_MANY_REQUESTS = 429
        response.setContentType("application/json;charset=UTF-8");
        
        Result result = Result.error(429, "請勿頻繁操作");
        
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonResponse = objectMapper.writeValueAsString(result);
        
        response.getWriter().write(jsonResponse);
    }
    
    /**
     * 请求信息内部类
     */
    private static class RequestInfo {
        private final AtomicInteger count = new AtomicInteger(0);
        private volatile long firstRequestTime = System.currentTimeMillis();
        
        public void increment(int timeWindow) {
            // 检查是否需要重置计数器（超过时间窗口）
            long currentTime = System.currentTimeMillis();
            if (currentTime - firstRequestTime > timeWindow * 1000L) {
                // 重置计数器
                count.set(0);
                firstRequestTime = currentTime;
            }
            
            count.incrementAndGet();
        }
        
        public boolean isOverLimit(int maxRequests) {
            return count.get() >= maxRequests;
        }
        
        public long getFirstRequestTime() {
            return firstRequestTime;
        }
    }
}