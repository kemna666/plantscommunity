package com.plantscommunity.plants_backend.controller;

import com.plantscommunity.plants_backend.utils.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API根路径控制器
 * 用于处理/api/根路径的请求，返回成功响应
 * 使用直接的路径映射以避免与静态资源处理冲突
 */
@RestController
public class RootController {

    private static final Logger logger = LoggerFactory.getLogger(RootController.class);

    /**
     * 处理/api/根路径的GET请求
     * 直接使用完整路径，而不是依赖类级别的@RequestMapping和空字符串方法映射
     * 这样可以避免Spring Boot将其误认为是静态资源请求
     * 
     * @return 成功响应
     */
    @GetMapping("/api/")
    public Result getRoot() {
        logger.info("接收到/api/根路径请求，已正确路由到控制器方法");
        return Result.success("API服务正常运行");
    }
}