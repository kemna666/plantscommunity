package com.plantscommunity.plants_backend.dto;

// 登录请求DTO：接收前端登录参数（手机号+密码）
public class LoginDTO {
    private String phone; // 手机号
    private String password; // 密码
    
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
}