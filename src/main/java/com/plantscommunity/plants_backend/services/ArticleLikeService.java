package com.plantscommunity.plants_backend.services;


import com.plantscommunity.plants_backend.entity.ArticleLike;

import java.util.List;

/**
 * 文章点赞服务接口
 */
public interface ArticleLikeService {
    
    // 点赞文章
    boolean likeArticle(Long userId, Long articleId);
    
    // 取消点赞文章
    boolean unlikeArticle(Long userId, Long articleId);
    
    // 检查用户是否已点赞文章
    boolean isArticleLiked(Long userId, Long articleId);
    
    // 根据用户ID获取点赞的文章ID列表
    List<Long> getLikedArticleIdsByUserId(Long userId);
    
    // 根据文章ID获取点赞数
    int getArticleLikeCount(Long articleId);
    
    // 根据用户ID（作者ID）获取所有文章的总点赞数
    int getUserReceivedLikesCount(Long userId);
    
    // 分页获取用户点赞的文章记录
    List<ArticleLike> getUserLikes(Long userId, int page, int pageSize);
    
    // 分页获取文章的点赞记录
    List<ArticleLike> getArticleLikes(Long articleId, int page, int pageSize);
    
    // 基本CRUD方法
    ArticleLike save(ArticleLike articleLike);
    ArticleLike findById(Long id);
    List<ArticleLike> findAll();
    boolean deleteById(Long id);
}