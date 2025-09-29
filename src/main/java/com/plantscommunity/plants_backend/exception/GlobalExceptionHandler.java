package com.plantscommunity.plants_backend.exception;


import com.plantscommunity.plants_backend.utils.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import jakarta.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.logging.Logger;

/**
 * 全局异常处理器
 * 处理系统中所有的异常，并返回统一的响应格式
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = Logger.getLogger(GlobalExceptionHandler.class.getName());
    
    /**
     * 打印请求详情
     */
    private void logRequestDetails(HttpServletRequest request, Exception e) {
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("\n==================== EXCEPTION OCCURRED ====================");
        logMessage.append("\nRequest URL: ").append(request.getRequestURL());
        logMessage.append("\nRequest Method: ").append(request.getMethod());
        logMessage.append("\nClient IP: ").append(request.getRemoteAddr());
        
        // 打印请求头
        Enumeration<String> headerNames = request.getHeaderNames();
        if (headerNames != null) {
            logMessage.append("\nRequest Headers:");
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                logMessage.append("\n  ").append(headerName).append(": ").append(request.getHeader(headerName));
            }
        }
        
        // 打印异常信息
        logMessage.append("\nException: ").append(e.getClass().getName());
        logMessage.append("\nMessage: ").append(e.getMessage());
        logMessage.append("\nStack Trace:");
        
        // 打印完整的异常堆栈
        System.err.println(logMessage);
        e.printStackTrace();
        System.err.println("==========================================================\n");
    }
    
    /**
     * 处理自定义基础异常
     */
    @ExceptionHandler(BaseException.class)
    public Result handleBaseException(BaseException e, HttpServletRequest request) {
        logger.severe("BaseException: " + e.getMessage() + ", Request: " + request.getRequestURI());
        Integer code = e.getCode() != null ? e.getCode() : 500;
        return Result.error(code, e.getMessage());
    }
    
    /**
     * 处理用户相关异常
     */
    @ExceptionHandler(UserException.class)
    public Result handleUserException(UserException e, HttpServletRequest request) {
        logger.severe("UserException: " + e.getMessage() + ", Request: " + request.getRequestURI());
        Integer code = e.getCode() != null ? e.getCode() : 400;
        return Result.error(code, e.getMessage());
    }
    
    /**
     * 处理数据库相关异常
     */
    @ExceptionHandler(SQLException.class)
    public Result handleSQLException(SQLException e, HttpServletRequest request) {
        logger.severe("SQLException: " + e.getMessage() + ", Request: " + request.getRequestURI());
        e.printStackTrace();
        return Result.error(500, "数据库操作失败，请稍后再试");
    }
    
    /**
     * 处理404异常
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public Result handleNoHandlerFoundException(NoHandlerFoundException e, HttpServletRequest request) {
        logger.severe("NoHandlerFoundException: " + e.getMessage() + ", Request: " + request.getRequestURI());
        return Result.error(404, "请求的资源不存在");
    }
    
    /**
     * 处理所有未捕获的异常
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e, HttpServletRequest request) {
        logger.severe("Exception: " + e.getMessage() + ", Request: " + request.getRequestURI());
        
        // 打印完整的请求详情和异常堆栈
        logRequestDetails(request, e);
        
        return Result.error(500, "系统内部错误，请稍后再试");
    }
}