package com.plantscommunity.plants_backend.repository;


import com.plantscommunity.plants_backend.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

//文章访问接口
@Repository
public interface ArticleRepository {
    //获取文章列表
    @Query("select a from Article a")
    List<Article> getArticleList();
    //根据用户名获取文章列表
    @Query("select a from Article a where a.author = ?1")
    List<Article> getArticleListByUsername(String username);
    //增加浏览量
    @Modifying
    @Query("update Article a set a.views = a.views + 1 where a.id = ?1")
    void addViews(Long id);
    //增加点
    @Modifying
    @Query("update Article a set a.likes = a.likes + 1 where a.id = ?1")
    void addLikes(Long id);
    //减少点
    @Modifying
    @Query("update Article a set a.likes = a.likes - 1 where a.id = ?1")
    void minusLikes(Long id);
    //增加收藏
    @Modifying
    @Query("update Article a set a.collections = a.collections + 1 where a.id = ?1")
    void addCollections(Long id);
    //减少收藏
    @Modifying
    @Query("update Article a set a.collections = a.collections - 1 where a.id = ?1")
    void minusCollections(Long id);
    //增加评论
    @Modifying
    @Query("update Article a set a.comments = a.comments + 1 where a.id = ?1")
    void addComments(Long id);
    //减少评论
    @Modifying
    @Query("update Article a set a.comments = a.comments - 1 where a.id = ?1")
    void minusComments(Long id);
    // 分页查询所有文章，按发布时间倒序
    Page<Article> findAll(Pageable pageable);

    // 分页查询用户的文章，按发布时间倒序
    Page<Article> findByAuthorId(Long authorId, Pageable pageable);
}
