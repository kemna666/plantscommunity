package com.plantscommunity.plants_backend.impls;

import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.exception.UserException;
import com.plantscommunity.plants_backend.services.AuthService;
import com.plantscommunity.plants_backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import jakarta.annotation.Resource;

@Service
public class AuthServiceImpl implements AuthService {
    
    @Resource
    private UserService userService;
    
    // 密码加密器
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Override
    public User userLogin(String phone, String password) {
        if (!StringUtils.hasText(phone) || !StringUtils.hasText(password)) {
            throw new UserException(400, "Phone and password are required");
        }
        
        User user = userService.getUserByPhone(phone);
        if (user == null) {
            throw new UserException(404, "User not found with this phone number");
        }
        
        // 添加临时解决方案：同时支持明文密码和加密密码的验证
        // 1. 首先尝试正常的BCrypt密码验证
        boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());
        
        // 2. 如果BCrypt验证失败，且存储的密码看起来是明文（长度小于20且不包含$字符），则直接比较明文
        if (!passwordMatches && user.getPassword().length() < 20 && !user.getPassword().contains("$")) {
            passwordMatches = password.equals(user.getPassword());
        }
        
        if (!passwordMatches) {
            throw new UserException(401, "Invalid password");
        }
        
        return user;
    }
    
    @Override
    public User userRegister(User user, String verifyCode) {
        if (user == null || !StringUtils.hasText(user.getPhone()) || !StringUtils.hasText(user.getPassword()) || !StringUtils.hasText(verifyCode)) {
            throw new UserException(400, "Required user information is missing");
        }
        
        // 检查用户是否已存在
        if (userService.getUserByPhone(user.getPhone()) != null) {
            throw new UserException(409, "User with this phone number already exists");
        }
        
        // 实际实现中，这里应该验证验证码是否正确
        // 检查验证码是否与缓存中存储的匹配
        // 这里为了演示，我们简单使用硬编码的验证码
        if (!"123456".equals(verifyCode)) {
            throw new UserException(400, "Invalid verification code");
        }
        
        // 加密密码
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userService.save(user);
    }
    
    @Override
    public boolean sendVerifyCode(String phone, String type) {
        if (!StringUtils.hasText(phone)) {
            throw new UserException(400, "Phone number is required");
        }
        
        // 验证类型参数
        if (type == null) {
            type = "register"; // 默认类型为注册
        }
        
        // 对于注册类型，用户应该不存在；对于重置密码类型，用户应该存在
        if ("register".equals(type)) {
            if (userService.getUserByPhone(phone) != null) {
                throw new UserException(409, "User with this phone number already exists");
            }
        } else if ("reset".equals(type)) {
            if (userService.getUserByPhone(phone) == null) {
                throw new UserException(404, "User not found with this phone number");
            }
        }
        
        // 模拟环境中，固定生成验证码123456
        String verifyCode = "123456";
        
        // 记录日志，显示发送的验证码，便于测试
        System.out.println("[模拟环境] 验证码已发送到手机: " + phone + ", 验证码为: " + verifyCode);
        System.out.println("[模拟环境] 验证码类型: " + type);
        System.out.println("[模拟环境] 验证码有效期: 5分钟");
        
        // 实际实现中，这里应该调用短信服务发送验证码
        // 并将验证码存储在缓存中，设置过期时间
        // 这里为了演示，直接返回true
        return true;
    }
    
    @Override
    public boolean resetPassword(String phone, String verifyCode, String newPassword) {
        if (!StringUtils.hasText(phone) || !StringUtils.hasText(verifyCode) || !StringUtils.hasText(newPassword)) {
            throw new UserException(400, "All parameters are required");
        }
        
        User user = userService.getUserByPhone(phone);
        if (user == null) {
            throw new UserException(404, "User not found with this phone number");
        }
        
        // 实际实现中，这里应该验证验证码是否正确
        // 检查验证码是否与缓存中存储的匹配
        // 这里为了演示，我们简单使用硬编码的验证码
        if (!"123456".equals(verifyCode)) {
            throw new UserException(400, "Invalid verification code");
        }
        
        // 加密新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        
        userService.save(user);
        return true;
    }
}