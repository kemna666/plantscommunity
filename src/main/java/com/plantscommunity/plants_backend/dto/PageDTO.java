package com.plantscommunity.plants_backend.dto;

// 分页请求DTO：接收前端分页参数
public class PageDTO {
    private Integer pageNum = 1; // 页码（默认第1页）
    private Integer pageSize = 10; // 每页条数（默认10条）
    
    // Getters and Setters
    public Integer getPageNum() {
        return pageNum;
    }
    
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}