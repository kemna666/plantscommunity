package com.plantscommunity.plants_backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "article_likes")
public class ArticleLike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "user_id",nullable = false)
    private long userId;
    @Column(name = "article_id",nullable = false)
    private long articleId;
    @Column(name = "like_date",nullable = false)
    private LocalDateTime likeDate;
    //
    public ArticleLike(){
        this.likeDate = LocalDateTime.now();
    }
    public ArticleLike(long userId, long articleId){
        this.userId = userId;
        this.articleId = articleId;
        this.likeDate = LocalDateTime.now();
    }
    //get和set方法，实用性存疑
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public long getUserId() {
        return userId;
    }
    public void setUserId(long userId) {
        this.userId = userId;
    }
    public long getArticleId() {
        return articleId;
    }
    public void setArticleId(long articleId) {
        this.articleId = articleId;
    }
    public LocalDateTime getLikeDate() {
        return likeDate;
    }
    public void setLikeDate(LocalDateTime likeDate) {
        this.likeDate = likeDate;
    }

}
