package com.plantscommunity.plants_backend.controller;


import com.plantscommunity.plants_backend.dto.*;
import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.services.AuthService;
import com.plantscommunity.plants_backend.utils.JwtUtils;
import com.plantscommunity.plants_backend.utils.Result;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Resource
    private AuthService authService;
    
    @Resource
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public Result login(@RequestBody LoginRequest loginRequest) {
        System.out.println("===== Login request started =====");
        System.out.println("Login request received for phone: " + loginRequest.getPhone());
        logger.info("Login request received for phone: {}", loginRequest.getPhone());
        
        if (loginRequest == null || loginRequest.getPhone() == null || loginRequest.getPhone().isEmpty() || 
            loginRequest.getPassword() == null || loginRequest.getPassword().isEmpty()) {
            System.out.println("Login request failed: missing phone or password");
            logger.error("Login request failed: missing phone or password");
            // 抛出异常，由全局异常处理器捕获处理
            throw new IllegalArgumentException("Phone and password are required");
        }
        
        try {
            System.out.println("===== BEGIN LOGIN PROCESS =====");
            System.out.println("Attempting to login user with phone: " + loginRequest.getPhone());
            logger.info("Attempting to login user with phone: {}", loginRequest.getPhone());
            
            // 检查AuthService是否为null
            System.out.println("AuthService is null: " + (authService == null));
            
            // 打印loginRequest的详细信息（不打印密码）
            System.out.println("Login request details: phone=" + loginRequest.getPhone());
            
            // 执行登录操作
            System.out.println("About to call authService.userLogin()");
            User user = authService.userLogin(loginRequest.getPhone(), loginRequest.getPassword());
            System.out.println("User login result: " + (user != null ? "success" : "failed"));
            System.out.println("===== END LOGIN PROCESS =====");
            
            if (user != null) {
                System.out.println("User logged in successfully: " + loginRequest.getPhone());
                logger.info("User logged in successfully: {}", loginRequest.getPhone());
                
                // 检查JwtUtils是否为null
                System.out.println("JwtUtils is null: " + (jwtUtils == null));
                
                // 使用JwtUtils生成token，而不是UUID
                String token = jwtUtils.generateToken(user.getPhone());
                System.out.println("Token generated: " + token);
                
                long expiresAt = Instant.now().plus(7, ChronoUnit.DAYS).toEpochMilli();
                String refreshToken = UUID.randomUUID().toString();
                
                // 将User转换为UserDTO，避免返回敏感信息
                UserDTO userDTO = UserDTO.fromEntity(user);
                System.out.println("UserDTO created successfully");
                logger.info("UserDTO created successfully");
                
                // 创建一个Map来存储登录响应数据
                Map<String, Object> data = new HashMap<>();
                data.put("user", userDTO);
                data.put("token", token);
                data.put("expiresAt", expiresAt);
                data.put("refreshToken", refreshToken);
                System.out.println("Login response data prepared");
                logger.info("Login response data prepared");
                
                // 返回Result对象，保持一致的响应格式
                Result result = Result.success(data);
                System.out.println("Result object created: " + result);
                System.out.println("Login request completed successfully");
                logger.info("Login request completed successfully");
                System.out.println("===== Login request ended =====");
                return result;
            } else {
                System.out.println("Login failed: invalid phone or password for " + loginRequest.getPhone());
                logger.error("Login failed: invalid phone or password for {}", loginRequest.getPhone());
                // 抛出异常，由全局异常处理器捕获处理
                throw new RuntimeException("Invalid phone or password");
            }
        } catch (Exception e) {
            System.out.println("EXCEPTION OCCURRED: " + e.getMessage());
            e.printStackTrace();
            logger.error("Exception during login process: {}", e.getMessage(), e);
            System.out.println("===== Login request failed =====");
            throw e;
        }
    }

    @PostMapping("/register")
    public Result register(@RequestBody RegisterRequest registerRequest) {
        if (registerRequest == null || registerRequest.getPhone() == null || registerRequest.getPhone().isEmpty() || 
            registerRequest.getPassword() == null || registerRequest.getPassword().isEmpty() ||
            registerRequest.getVerifyCode() == null || registerRequest.getVerifyCode().isEmpty()) {
            throw new IllegalArgumentException("Required registration information is missing");
        }
        
        // 创建User对象
        User user = new User();
        user.setPhone(registerRequest.getPhone());
        user.setPassword(registerRequest.getPassword());
        user.setUsername(registerRequest.getName());
        
        User registeredUser = authService.userRegister(user, registerRequest.getVerifyCode());
        if (registeredUser != null) {
            // 使用JwtUtils生成token
            String token = jwtUtils.generateToken(registeredUser.getPhone());
            long expiresAt = Instant.now().plus(7, ChronoUnit.DAYS).toEpochMilli();
            String refreshToken = UUID.randomUUID().toString();
            
            // 将User转换为UserDTO，避免返回敏感信息
            UserDTO userDTO = UserDTO.fromEntity(registeredUser);
            
            // 创建一个Map来存储登录响应数据
            Map<String, Object> data = new HashMap<>();
            data.put("user", userDTO);
            data.put("token", token);
            data.put("expiresAt", expiresAt);
            data.put("refreshToken", refreshToken);
            
            // 返回Result对象，保持一致的响应格式
            return Result.success(data);
        } else {
            throw new RuntimeException("Registration failed");
        }
    }

    @PostMapping("/sendVerifyCode")
    public Result sendVerifyCode(@RequestBody VerifyCodeRequest verifyCodeRequest) {
        if (verifyCodeRequest == null || verifyCodeRequest.getPhone() == null || verifyCodeRequest.getPhone().isEmpty()) {
            throw new IllegalArgumentException("Phone number is required");
        }
        
        boolean success = authService.sendVerifyCode(verifyCodeRequest.getPhone(), verifyCodeRequest.getType());
        if (success) {
            return Result.success();
        } else {
            throw new RuntimeException("Failed to send verification code");
        }
    }

    @PostMapping("/resetPassword")
    public Result resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest) {
        if (resetPasswordRequest == null || resetPasswordRequest.getPhone() == null || resetPasswordRequest.getPhone().isEmpty() ||
            resetPasswordRequest.getVerifyCode() == null || resetPasswordRequest.getVerifyCode().isEmpty() ||
            resetPasswordRequest.getNewPassword() == null || resetPasswordRequest.getNewPassword().isEmpty()) {
            throw new IllegalArgumentException("All parameters are required");
        }
        
        boolean success = authService.resetPassword(resetPasswordRequest.getPhone(), 
                                                  resetPasswordRequest.getVerifyCode(), 
                                                  resetPasswordRequest.getNewPassword());
        if (success) {
            return Result.success();
        } else {
            throw new RuntimeException("Invalid verification code or phone number");
        }
    }
}