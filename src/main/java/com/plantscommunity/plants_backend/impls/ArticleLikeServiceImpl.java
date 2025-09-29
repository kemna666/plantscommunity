package com.plantscommunity.plants_backend.impls;

import com.plantscommunity.plants_backend.entity.ArticleLike;
import com.plantscommunity.plants_backend.repository.ArticleLikeRepository;
import com.plantscommunity.plants_backend.services.ArticleLikeService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 文章点赞服务实现类
 */
@Service
@Transactional
public class ArticleLikeServiceImpl implements ArticleLikeService {
    
    @Resource
    private ArticleLikeRepository articleLikeRepository;
    
    @Override
    public boolean likeArticle(Long userId, Long articleId) {
        // 检查是否已经点赞
        if (isArticleLiked(userId, articleId)) {
            return false;
        }
        
        ArticleLike articleLike = new ArticleLike(userId, articleId);
        return save(articleLike) != null;
    }
    
    @Override
    public boolean unlikeArticle(Long userId, Long articleId) {
        // 检查是否已经点赞
        if (!isArticleLiked(userId, articleId)) {
            return false;
        }
        
        articleLikeRepository.deleteByUserIdAndArticleId(userId, articleId);
        return true;
    }
    
    @Override
    public boolean isArticleLiked(Long userId, Long articleId) {
        return articleLikeRepository.existsByUserIdAndArticleId(userId, articleId);
    }
    
    @Override
    public List<Long> getLikedArticleIdsByUserId(Long userId) {
        if (userId == null) {
            return List.of();
        }
        return articleLikeRepository.findArticleIdsByUserId(userId);
    }
    
    @Override
    public int getArticleLikeCount(Long articleId) {
        if (articleId == null) {
            return 0;
        }
        return articleLikeRepository.countByArticleId(articleId);
    }
    
    @Override
    public int getUserReceivedLikesCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        return articleLikeRepository.countByArticleAuthorId(userId);
    }
    
    @Override
    public List<ArticleLike> getUserLikes(Long userId, int page, int pageSize) {
        if (userId == null) {
            return List.of();
        }
        // 转换为0-based页码
        int zeroBasedPage = page > 0 ? page - 1 : 0;
        PageRequest pageable = PageRequest.of(zeroBasedPage, pageSize);
        return articleLikeRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable);
    }
    
    @Override
    public List<ArticleLike> getArticleLikes(Long articleId, int page, int pageSize) {
        if (articleId == null) {
            return List.of();
        }
        // 转换为0-based页码
        int zeroBasedPage = page > 0 ? page - 1 : 0;
        PageRequest pageable = PageRequest.of(zeroBasedPage, pageSize);
        return articleLikeRepository.sfindByArticleIdOrderByCreatedAtDesc(articleId, pageable);
    }
    
    // 基本CRUD方法实现
    @Override
    public ArticleLike save(ArticleLike articleLike) {
        if (articleLike == null) {
            return null;
        }
        return articleLikeRepository.save(articleLike);
    }
    
    @Override
    public ArticleLike findById(Long id) {
        if (id == null) {
            return null;
        }
        Optional<ArticleLike> optional = articleLikeRepository.findById(id);
        return optional.orElse(null);
    }
    
    @Override
    public List<ArticleLike> findAll() {
        return articleLikeRepository.findAll();
    }
    
    @Override
    public boolean deleteById(Long id) {
        if (id == null || !articleLikeRepository.existsById(id)) {
            return false;
        }
        articleLikeRepository.deleteById(id);
        return true;
    }
}