package com.plantscommunity.plants_backend.exception;

/**
 * 自定义基础异常类
 * 所有自定义异常都应继承此类
 */
public class BaseException extends RuntimeException {
    
    private Integer code; // 异常状态码
    
    public BaseException(String message) {
        super(message);
    }
    
    public BaseException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    
    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public BaseException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }
    
    public Integer getCode() {
        return code;
    }
    
    public void setCode(Integer code) {
        this.code = code;
    }
}