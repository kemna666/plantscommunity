package com.plantscommunity.plants_backend.services;

import com.plantscommunity.plants_backend.entity.User;

public interface AuthService {
    User userLogin(String phone, String password);

    User userRegister(User user, String verifyCode);

    boolean sendVerifyCode(String phone, String type);
    boolean resetPassword(String phone, String verifyCode, String newPassword);
}