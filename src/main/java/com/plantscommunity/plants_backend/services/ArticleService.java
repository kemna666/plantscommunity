package com.plantscommunity.plants_backend.services;

import java.util.List;

import com.plantscommunity.plants_backend.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ArticleService {
    // 基本CRUD操作
    Article save(Article article);
    Article findById(Long id);
    List<Article> findAll();
    void deleteById(Long id);
    
    // 自定义操作
    void incrementViews(Long articleId);
    void incrementLikes(Long articleId);
    void decrementLikes(Long articleId);
    
    // 根据用户ID查询文章
    List<Article> findByAuthorId(Long authorId);
    
    // 分页查询所有文章
    Page<Article> findAll(Pageable pageable);
    
    // 分页查询用户的文章
    Page<Article> findByAuthorId(Long authorId, Pageable pageable);
    
    // 获取用户点赞的文章列表（分页）
    Page<Article> getLikedArticlesByUser(Long userId, Pageable pageable);
}