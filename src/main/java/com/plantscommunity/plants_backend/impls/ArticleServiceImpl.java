package com.plantscommunity.plants_backend.impls;


import com.plantscommunity.plants_backend.entity.Article;
import com.plantscommunity.plants_backend.repository.ArticleLikeRepository;
import com.plantscommunity.plants_backend.repository.ArticleRepository;
import com.plantscommunity.plants_backend.services.ArticleService;
import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Collections;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * 文章服务实现类
 */
@Service
public class ArticleServiceImpl implements ArticleService {
    
    @Resource
    private ArticleRepository articleRepository;
    
    @Resource
    private ArticleLikeRepository articleLikeRepository;
    
    @Override
    @Transactional
    public void incrementViews(Long articleId) {
        if (articleId == null) {
            return;
        }
        articleRepository.addViews(articleId);
    }
    
    @Override
    @Transactional
    public void incrementLikes(Long articleId) {
        if (articleId == null) {
            return;
        }
        articleRepository.addLikes(articleId);
    }
    
    @Override
    @Transactional
    public void decrementLikes(Long articleId) {
        if (articleId == null) {
            return;
        }
        articleRepository.minusLikes(articleId);
    }
    
    @Override
    public Article save(Article article) {
        return articleRepository.save(article);
    }
    
    @Override
    public Article findById(Long id) {
        return articleRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<Article> findAll() {
        return articleRepository.findAll();
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        articleRepository.deleteById(id);
    }
    
    @Override
    public List<Article> findByAuthorId(Long authorId) {
        if (authorId == null) {
            return List.of();
        }
        return articleRepository.findByAuthorId(authorId);
    }
    
    @Override
    public Page<Article> findAll(Pageable pageable) {
        return articleRepository.findAllByOrderByCreateTimeDesc(pageable);
    }
    
    @Override
    public Page<Article> findByAuthorId(Long authorId, Pageable pageable) {
        if (authorId == null) {
            return Page.empty();
        }
        return articleRepository.findByAuthorIdOrderByCreateTimeDesc(authorId, pageable);
    }
    
    @Override
    public Page<Article> getLikedArticlesByUser(Long userId, Pageable pageable) {
        if (userId == null) {
            return Page.empty();
        }
        
        // 获取用户点赞的所有文章ID
        List<Long> likedArticleIds = articleLikeRepository.findArticleIdsByUserId(userId);
        
        if (likedArticleIds.isEmpty()) {
            return Page.empty();
        }
        
        // 计算分页
        int startIndex = (int) pageable.getOffset();
        int endIndex = Math.min(startIndex + pageable.getPageSize(), likedArticleIds.size());
        
        // 如果起始索引已经超过了列表大小，返回空页
        if (startIndex >= likedArticleIds.size()) {
            return Page.empty(pageable);
        }
        
        // 获取当前页的文章ID
        List<Long> currentPageArticleIds = likedArticleIds.subList(startIndex, endIndex);
        
        // 根据ID列表获取文章对象
        List<Article> articles = articleRepository.findAllById(currentPageArticleIds);
        
        // 确保文章顺序与ID列表顺序一致
        List<Article> sortedArticles = new java.util.ArrayList<>(articles);
        sortedArticles.sort((a1, a2) -> {
            int index1 = currentPageArticleIds.indexOf(a1.getId());
            int index2 = currentPageArticleIds.indexOf(a2.getId());
            return Integer.compare(index1, index2);
        });
        
        // 创建分页结果
        return new PageImpl<>(sortedArticles, pageable, likedArticleIds.size());
    }
}