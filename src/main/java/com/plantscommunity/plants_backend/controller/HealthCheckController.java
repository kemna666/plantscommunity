package com.plantscommunity.plants_backend.controller;


import com.plantscommunity.plants_backend.utils.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 健康检查控制器
 * 用于验证API服务是否正常运行
 */
@RestController
public class HealthCheckController {

    /**
     * 健康检查端点
     * @return 成功响应
     */
    @GetMapping("/api/health")
    public Result healthCheck() {
        return Result.success("API服务健康运行中");
    }
}