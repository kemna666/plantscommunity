package com.plantscommunity.plants_backend.dto;

public class LoginResponse {
    private UserDTO user;
    private String token;
    private long expiresAt;
    private String refreshToken;

    public LoginResponse() {
    }

    public LoginResponse(UserDTO user, String token, long expiresAt, String refreshToken) {
        this.user = user;
        this.token = token;
        this.expiresAt = expiresAt;
        this.refreshToken = refreshToken;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(long expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}