package com.plantscommunity.plants_backend.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


import java.time.LocalDateTime;


@Entity
@Table(name = "article")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title")
    private String title;
    @Column(name = "content")
    private String content;
    @Column(name = "author")
    private String author;
    @Column(name = "author_id")
    private Long authorId;
    @Column(name = "create_time")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime create_time;
    @Column(name = "likes")
    private Integer likes;
    @Column(name = "views")
    private Integer views;
    @Column(name = "collections")
    private Integer collections;
    @Column(name = "comments")
    private Integer comments;
    // 添加封面图片URL字段
    @Column(name = "cover_image")
    private String coverImage;
    // 添加文章内图片URL字段
    @Column(name = "image_urls")
    private String imageUrls;




    public void setComments(Integer comments) {
        this.comments = comments;
    }
    public Integer getComments() {
        return comments;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }
    public void setLikes(Integer likes) {
        this.likes = likes;
    }
    public Integer getLikes() {
        return likes;
    }
    public void setViews(Integer views) {
        this.views = views;
    }
    public Integer getViews() {
        return views;
    }
    public LocalDateTime getCreate_time(){
        return create_time;
    }
    public void setCreate_time(LocalDateTime create_time){
        this.create_time = create_time;
    }
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
    public Long getAuthorId() {
        return authorId;
    }
    public void setCollections(Integer collections) {
        this.collections = collections;
    }
    public Integer getCollections() {
        return collections;
    }
    
    // Cover image getters and setters
    public String getCoverImage() {
        return coverImage;
    }
    
    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
    
    // Image URLs getters and setters
    public String getImageUrls() {
        return imageUrls;
    }
    
    public void setImageUrls(String imageUrls) {
        this.imageUrls = imageUrls;
    }

}