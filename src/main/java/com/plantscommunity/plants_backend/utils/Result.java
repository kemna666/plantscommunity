package com.plantscommunity.plants_backend.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 统一API响应格式：所有接口返回此格式，便于前端处理
public class Result {
    private String status; // 状态："success" 或 "error"
    private Object data; // 业务数据
    private String message; // 错误信息
    private Integer code; // 错误码
    private String timestamp; // 时间戳
    private String version = "1.0"; // 版本号
    
    // 无参构造器
    public Result() {
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
    }
    
    // 全参构造器
    public Result(String status, Object data, String message, Integer code) {
        this.status = status;
        this.data = data;
        this.message = message;
        this.code = code;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
    }

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    // 成功响应（无数据）
    public static Result success() {
        Result result = new Result();
        result.setStatus("success");
        result.setData(new HashMap<>());
        result.setMessage("操作成功");
        result.setCode(200);
        return result;
    }
    
    // 成功响应（有数据）
    public static Result success(Object data) {
        Result result = new Result();
        result.setStatus("success");
        result.setData(data);
        result.setMessage("操作成功");
        result.setCode(200);
        return result;
    }
    
    // 成功响应（带消息）
    public static Result success(String message) {
        Result result = new Result();
        result.setStatus("success");
        result.setData(new HashMap<>());
        result.setMessage(message);
        result.setCode(200);
        return result;
    }
    
    // 失败响应
    public static Result error(Integer code, String message) {
        Result result = new Result();
        result.setStatus("error");
        result.setData(new HashMap<>());
        result.setMessage(message);
        result.setCode(code);
        return result;
    }

    // 链式添加数据（方便多数据返回）
    public Result add(String key, Object value) {
        if (this.data == null) {
            this.data = new HashMap<>();
        }
        
        if (this.data instanceof Map) {
            ((Map<String, Object>) this.data).put(key, value);
        }
        return this;
    }
    
    // 内部类：分页信息
    public static class PageInfo {
        private int number;
        private int size;
        private long totalElements;
        private int totalPages;
        
        // Getters and Setters
        public int getNumber() {
            return number;
        }
        
        public void setNumber(int number) {
            this.number = number;
        }
        
        public int getSize() {
            return size;
        }
        
        public void setSize(int size) {
            this.size = size;
        }
        
        public long getTotalElements() {
            return totalElements;
        }
        
        public void setTotalElements(long totalElements) {
            this.totalElements = totalElements;
        }
        
        public int getTotalPages() {
            return totalPages;
        }
        
        public void setTotalPages(int totalPages) {
            this.totalPages = totalPages;
        }
    }
    
    // 内部类：植物列表数据
    public static class PlantListData {
        private List<?> content;
        private PageInfo page;
        
        // Getters and Setters
        public List<?> getContent() {
            return content;
        }
        
        public void setContent(List<?> content) {
            this.content = content;
        }
        
        public PageInfo getPage() {
            return page;
        }
        
        public void setPage(PageInfo page) {
            this.page = page;
        }
    }
}