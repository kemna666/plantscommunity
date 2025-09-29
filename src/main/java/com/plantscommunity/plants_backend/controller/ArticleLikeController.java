package com.plantscommunity.plants_backend.controller;


import com.plantscommunity.plants_backend.entity.ArticleLike;
import com.plantscommunity.plants_backend.services.ArticleLikeService;
import com.plantscommunity.plants_backend.utils.Result;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 文章点赞控制器
 */
@RestController
@RequestMapping("/api/article-likes")
public class ArticleLikeController {
    
    @Resource
    private ArticleLikeService articleLikeService;
    
    /**
     * 点赞文章
     */
    @PostMapping
    public Result likeArticle(
            @RequestParam Long userId,
            @RequestParam Long articleId) {
        if (userId == null || articleId == null) {
            return Result.error(400, "User ID and Article ID are required");
        }
        
        boolean success = articleLikeService.likeArticle(userId, articleId);
        if (success) {
            return Result.success();
        } else {
            return Result.error(400, "Already liked the article");
        }
    }
    
    /**
     * 取消点赞文章
     */
    @DeleteMapping
    public Result unlikeArticle(
            @RequestParam Long userId,
            @RequestParam Long articleId) {
        if (userId == null || articleId == null) {
            return Result.error(400, "User ID and Article ID are required");
        }
        
        boolean success = articleLikeService.unlikeArticle(userId, articleId);
        if (success) {
            return Result.success();
        } else {
            return Result.error(400, "Article not liked");
        }
    }
    
    /**
     * 检查用户是否已点赞文章
     */
    @GetMapping("/check")
    public Result checkArticleLike(
            @RequestParam Long userId,
            @RequestParam Long articleId) {
        if (userId == null || articleId == null) {
            return Result.error(400, "User ID and Article ID are required");
        }
        
        boolean liked = articleLikeService.isArticleLiked(userId, articleId);
        return Result.success(liked);
    }
    
    /**
     * 获取用户点赞的文章ID列表
     */
    @GetMapping("/user/{userId}")
    public Result getUserLikedArticleIds(
            @PathVariable Long userId) {
        if (userId == null) {
            return Result.error(400, "User ID is required");
        }
        
        List<Long> likedArticleIds = articleLikeService.getLikedArticleIdsByUserId(userId);
        return Result.success(likedArticleIds);
    }
    
    /**
     * 获取文章的点赞数
     */
    @GetMapping("/count/{articleId}")
    public Result getArticleLikeCount(
            @PathVariable Long articleId) {
        if (articleId == null) {
            return Result.error(400, "Article ID is required");
        }
        
        int likeCount = articleLikeService.getArticleLikeCount(articleId);
        return Result.success(likeCount);
    }
    
    /**
     * 分页获取用户的点赞记录
     */
    @GetMapping("/user/{userId}/records")
    public Result getUserLikeRecords(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        if (userId == null) {
            return Result.error(400, "User ID is required");
        }
        
        List<ArticleLike> userLikes = articleLikeService.getUserLikes(userId, page, pageSize);
        return Result.success(userLikes);
    }
    
    /**
     * 分页获取文章的点赞记录
     */
    @GetMapping("/article/{articleId}/records")
    public Result getArticleLikeRecords(
            @PathVariable Long articleId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        if (articleId == null) {
            return Result.error(400, "Article ID is required");
        }
        
        List<ArticleLike> articleLikes = articleLikeService.getArticleLikes(articleId, page, pageSize);
        return Result.success(articleLikes);
    }
}