package com.plantscommunity.plants_backend.mapper;

import com.plantscommunity.plants_backend.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// ArticleMapper.java
@Repository
public interface ArticleMapper extends JpaRepository<Article, Long> {
}