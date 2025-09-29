package com.plantscommunity.plants_backend.controller;

import com.plantscommunity.plants_backend.entity.Article;
import com.plantscommunity.plants_backend.services.ArticleService;
import com.plantscommunity.plants_backend.utils.JwtUtils;
import com.plantscommunity.plants_backend.utils.Result;
import com.plantscommunity.plants_backend.services.UserService;
import com.plantscommunity.plants_backend.entity.User;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * 文章控制器
 */
@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    
    @Resource
    private ArticleService articleService;
    
    @Resource
    private JwtUtils jwtUtils;
    
    @Resource
    private UserService userService;
    
    // 定义文件上传目录
    private static final String UPLOAD_DIR = "uploads/";
    
    /**
     * 获取文章列表（支持分页）
     */
    @GetMapping
    public Result getArticleList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 按发布时间倒序排序
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "create_time"));
        Page<Article> articlePage = articleService.findAll(pageable);
        return Result.success(articlePage);
    }
    
    /**
     * 获取文章详情
     */
    @GetMapping("/{id}")
    public Result getArticleById(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "Article ID is required");
        }
        
        Article article = articleService.findById(id);
        if (article == null) {
            return Result.error(404, "Article not found");
        }
        
        // 增加浏览量
        articleService.incrementViews(id);
        
        return Result.success(article);
    }
    
    /**
     * 创建文章
     */
    @PostMapping
    public Result createArticle(@RequestBody Article article) {
        if (article == null || article.getTitle() == null || article.getTitle().isEmpty() ||
                article.getContent() == null || article.getContent().isEmpty() ||
                article.getAuthor() == null) {
            return Result.error(400, "Required article information is missing");
        }
        
        Article savedArticle = articleService.save(article);
        if (savedArticle != null) {
            return Result.success(savedArticle);
        } else {
            return Result.error(500, "Failed to create article");
        }
    }
    
    /**
     * 更新文章
     */
    @PutMapping("/{id}")
    public Result updateArticle(@PathVariable Long id, @RequestBody Article article) {
        if (id == null || article == null) {
            return Result.error(400, "Article ID and data are required");
        }
        
        // 先检查文章是否存在
        Article existingArticle = articleService.findById(id);
        if (existingArticle == null) {
            return Result.error(404, "Article not found");
        }
        
        // 设置ID并保存
        article.setId(id);
        Article updatedArticle = articleService.save(article);
        return Result.success(updatedArticle);
    }
    
    /**
     * 删除文章
     */
    @DeleteMapping("/{id}")
    public Result deleteArticle(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "Article ID is required");
        }
        
        // 先检查文章是否存在
        Article article = articleService.findById(id);
        if (article == null) {
            return Result.error(404, "Article not found");
        }
        
        articleService.deleteById(id);
        return Result.success();
    }
    
    /**
     * 经过身份验证的用户删除自己的文章
     */
    @DeleteMapping("/{id}/me")
    public Result deleteMyArticle(HttpServletRequest request, @PathVariable Long id) {
        // 从请求头中获取JWT token
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            return Result.error(401, "未提供有效的认证令牌");
        }
        
        try {
            // 提取token
            token = token.substring(7);
            
            // 从token中获取用户手机号
            String phone = jwtUtils.getUsernameFromToken(token);
            
            // 根据手机号查找用户
            User user = userService.getUserByPhone(phone);
            if (user == null) {
                return Result.error(404, "用户不存在");
            }
            
            // 检查文章是否存在
            Article article = articleService.findById(id);
            if (article == null) {
                return Result.error(404, "文章不存在");
            }
            
            // 检查文章是否属于当前用户
            if (!article.getAuthorId().equals(user.getId())) {
                return Result.error(403, "您没有权限删除此文章");
            }
            
            // 删除文章
            articleService.deleteById(id);
            return Result.success("文章删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(500, "删除文章失败: " + e.getMessage());
        }
    }
    
    /**
     * 点赞文章
     */
    @PostMapping("/{id}/like")
    public Result likeArticle(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "Article ID is required");
        }
        
        articleService.incrementLikes(id);
        return Result.success();
    }
    
    /**
     * 取消点赞文章
     */
    @DeleteMapping("/{id}/like")
    public Result unlikeArticle(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "Article ID is required");
        }
        
        articleService.decrementLikes(id);
        return Result.success();
    }
    
    /**
     * 获取用户的文章列表（支持分页）
     */
    @GetMapping("/user/{userId}")
    public Result getUserArticles(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (userId == null) {
            return Result.error(400, "User ID is required");
        }
        
        // 按发布时间倒序排序
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "create_time"));
        Page<Article> userArticles = articleService.findByAuthorId(userId, pageable);
        return Result.success(userArticles);
    }
    
    /**
     * 获取用户点赞的文章列表（支持分页）
     */
    @GetMapping("/user/{userId}/liked")
    public Result getLikedArticlesByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (userId == null) {
            return Result.error(400, "User ID is required");
        }
        
        // 按点赞时间倒序排序
        Pageable pageable = PageRequest.of(page, size);
        Page<Article> likedArticles = articleService.getLikedArticlesByUser(userId, pageable);
        return Result.success(likedArticles);
    }
    
    /**
     * 上传文章图片
     */
    @PostMapping("/upload-image")
    public Result uploadArticleImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error(400, "请选择要上传的文件");
        }
        
        try {
            // 创建上传目录
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
            
            // 保存文件
            Path filePath = uploadPath.resolve(uniqueFilename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            // 返回文件访问URL
            String fileUrl = "/uploads/" + uniqueFilename;
            return Result.success(fileUrl);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.error(500, "文件上传失败: " + e.getMessage());
        }
    }
}