package com.plantscommunity.plants_backend.repository;


import com.plantscommunity.plants_backend.entity.ArticleLike;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文章点赞数据访问接口
 */
@Repository
public interface ArticleLikeRepository extends JpaRepository<ArticleLike, Long> {
    
    // 检查用户是否已点赞文章
    boolean existsByUserIdAndArticleId(Long userId, Long articleId);
    
    // 根据用户ID和文章ID删除点赞记录
    @Modifying
    void deleteByUserIdAndArticleId(Long userId, Long articleId);
    
    // 根据用户ID获取点赞的文章ID列表
    @Query("SELECT al.articleId FROM ArticleLike al WHERE al.userId = :userId")
    List<Long> findArticleIdsByUserId(Long userId);
    
    // 根据文章ID统计点赞数量
    int countByArticleId(Long articleId);
    
    // 根据用户ID获取点赞记录（分页）
    List<ArticleLike> findByUserIdOrderByCreatedAtDesc(Long userId, org.springframework.data.domain.Pageable pageable);
    
    // 根据文章ID获取点赞记录（分页）
    List<ArticleLike> findByArticleIdOrderByCreatedAtDesc(Long articleId, org.springframework.data.domain.Pageable pageable);
    
    // 根据作者ID统计所有文章的总点赞数
    @Query("SELECT COUNT(al.id) FROM ArticleLike al JOIN Article a ON al.articleId = a.id WHERE a.authorId = :authorId")
    int countByArticleAuthorId(Long authorId);

    @Query("SELECT al FROM ArticleLike al JOIN Article a ON al.articleId = a.id WHERE a.authorId = :authorId")
    List<ArticleLike> sfindByArticleIdOrderByCreatedAtDesc(Long articleId, PageRequest pageable);
}