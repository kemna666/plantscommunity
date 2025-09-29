package com.plantscommunity.plants_backend.controller;


import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.services.UserService;
import com.plantscommunity.plants_backend.utils.JwtUtils;
import com.plantscommunity.plants_backend.utils.Result;
import com.plantscommunity.plants_backend.dto.UserUpdateRequest;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Resource
    private UserService userService;
    
    @Resource
    private JwtUtils jwtUtils;

    @GetMapping
    public Result getAllUsers() {
        List<User> users = userService.findAll();
        return Result.success(users);
    }

    @GetMapping("/{id}")
    public Result getUserById(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        User user = userService.findById(id);
        if (user != null) {
            // 设置用户的关注数、粉丝数和收到的点赞数量
            user.setFollowing(userService.getUserFollowingCount(id));
            user.setFollowers(userService.getUserFollowerCount(id));
            return Result.success(user);
        } else {
            return Result.error(404, "User not found");
        }
    }

    @PostMapping
    public Result createUser(@RequestBody User user) {
        if (user == null) {
            return Result.error(400, "User information is required");
        }
        User savedUser = userService.save(user);
        if (savedUser != null) {
            return Result.success(savedUser);
        } else {
            return Result.error(500, "Failed to create user");
        }
    }

    @PutMapping("/{id}")
    public Result updateUser(@PathVariable Long id, @RequestBody User user) {
        if (id == null || user == null) {
            return Result.error(400, "User ID and user information are required");
        }
        user.setId(id);
        // 先检查用户是否存在
        User existingUser = userService.findById(id);
        if (existingUser == null) {
            return Result.error(404, "User not found");
        }
        // 执行更新操作
        User updatedUser = userService.save(user);
        if (updatedUser != null) {
            return Result.success(updatedUser);
        } else {
            return Result.error(500, "Failed to update user");
        }
    }

    @PutMapping("/{id}/avatar")
    public Result updateAvatar(@PathVariable Long id, @RequestParam String avatarUrl) {
        if (id == null || avatarUrl == null || avatarUrl.isEmpty()) {
            return Result.error(400, "User ID and avatar URL are required");
        }
        boolean success = userService.updateUserAvatar(id, avatarUrl);
        if (success) {
            return Result.success();
        } else {
            return Result.error(500, "Failed to update avatar");
        }
    }

    @PutMapping("/{id}/introduction")
    public Result updateIntroduction(@PathVariable Long id, @RequestParam String introduction) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        boolean success = userService.updateUserIntroduction(id, introduction);
        if (success) {
            return Result.success();
        } else {
            return Result.error(500, "Failed to update introduction");
        }
    }

    @PutMapping("/{id}/gender")
    public Result updateGender(@PathVariable Long id, @RequestParam String gender) {
        if (id == null || gender == null || gender.isEmpty()) {
            return Result.error(400, "User ID and gender are required");
        }
        boolean success = userService.updateUserGender(id, gender);
        if (success) {
            return Result.success();
        } else {
            return Result.error(500, "Failed to update gender");
        }
    }
    
    /**
     * 经过身份验证的用户更新自己的信息
     * 用户只能更新自己的信息
     */
    @PutMapping("/me")
    public Result updateMyProfile(HttpServletRequest request, @RequestBody UserUpdateRequest updateRequest) {
        // 从请求头中获取JWT token
        String token = request.getHeader("Authorization");
        logger.info("Update profile request received with token: {}", token);
        
        if (token == null || !token.startsWith("Bearer ")) {
            logger.warn("Invalid or missing authorization token");
            return Result.error(401, "未提供有效的认证令牌");
        }
        
        try {
            // 提取token
            token = token.substring(7);
            
            // 从token中获取用户手机号
            String phone = jwtUtils.getUsernameFromToken(token);
            logger.info("Token extracted phone: {}", phone);
            
            if (phone == null || phone.isEmpty()) {
                logger.warn("Phone number is null or empty in token");
                return Result.error(401, "令牌中未包含有效的用户信息");
            }
            
            // 根据手机号查找用户
            User user = userService.getUserByPhone(phone);
            logger.info("User found by phone: {}", user);
            
            if (user == null) {
                logger.warn("User not found for phone: {}", phone);
                return Result.error(404, "用户不存在");
            }
            
            // 更新用户信息
            if (updateRequest.getUsername() != null) {
                user.setUsername(updateRequest.getUsername());
            }
            if (updateRequest.getIntroduction() != null) {
                user.setIntroduction(updateRequest.getIntroduction());
            }
            if (updateRequest.getAvatar() != null) {
                user.setAvatar(updateRequest.getAvatar());
            }
            if (updateRequest.getGender() != null) {
                user.setGender(updateRequest.getGender());
            }
            if (updateRequest.getEmail() != null) {
                user.setEmail(updateRequest.getEmail());
            }
            
            // 保存更新后的用户信息
            User updatedUser = userService.save(user);
            logger.info("User profile updated successfully: {}", updatedUser);
            return Result.success(updatedUser);
        } catch (Exception e) {
            logger.error("Error updating user profile", e);
            return Result.error(500, "更新用户信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取当前登录用户的信息
     */
    @GetMapping("/me")
    public Result getMyProfile(HttpServletRequest request) {
        // 从请求头中获取JWT token
        String token = request.getHeader("Authorization");
        logger.info("Get profile request received with token: {}", token);
        
        if (token == null || !token.startsWith("Bearer ")) {
            logger.warn("Invalid or missing authorization token");
            return Result.error(401, "未提供有效的认证令牌");
        }
        
        try {
            // 提取token
            token = token.substring(7);
            
            // 从token中获取用户手机号
            String phone = jwtUtils.getUsernameFromToken(token);
            logger.info("Token extracted phone: {}", phone);
            
            if (phone == null || phone.isEmpty()) {
                logger.warn("Phone number is null or empty in token");
                return Result.error(401, "令牌中未包含有效的用户信息");
            }
            
            // 根据手机号查找用户
            User user = userService.getUserByPhone(phone);
            logger.info("User found by phone: {}", user);
            
            if (user == null) {
                logger.warn("User not found for phone: {}", phone);
                return Result.error(404, "用户不存在");
            }
            
            // 设置用户的关注数、粉丝数和收到的点赞数量
            user.setFollowing(userService.getUserFollowingCount(user.getId()));
            user.setFollowers(userService.getUserFollowerCount(user.getId()));
            
            logger.info("User profile retrieved successfully: {}", user);
            return Result.success(user);
        } catch (Exception e) {
            logger.error("Error retrieving user profile", e);
            return Result.error(500, "获取用户信息失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result deleteUser(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        try {
            userService.deleteById(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(500, "Failed to delete user");
        }
    }

}