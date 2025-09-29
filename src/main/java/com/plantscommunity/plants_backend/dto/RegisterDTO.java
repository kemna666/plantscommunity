package com.plantscommunity.plants_backend.dto;

// 注册请求DTO：接收前端注册参数
public class RegisterDTO {
    private String phone; // 手机号
    private String password; // 密码
    private String username; // 用户名
    
    // Getters and Setters
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
}