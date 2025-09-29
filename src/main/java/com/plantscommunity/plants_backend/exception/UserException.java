package com.plantscommunity.plants_backend.exception;

/**
 * 用户相关异常
 */
public class UserException extends BaseException {
    
    public UserException(String message) {
        super(message);
    }
    
    public UserException(Integer code, String message) {
        super(code, message);
    }
    
    public UserException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public UserException(Integer code, String message, Throwable cause) {
        super(code, message, cause);
    }
}