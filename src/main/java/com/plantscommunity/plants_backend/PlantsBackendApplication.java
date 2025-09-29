package com.plantscommunity.plants_backend;

import com.plantscommunity.plants_backend.entity.Article;
import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.repository.ArticleRepository;
import com.plantscommunity.plants_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDateTime;

//mark it is an entry of springboot
@SpringBootApplication
public class PlantsBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlantsBackendApplication.class, args);
    }

    // 配置密码加密器bean
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 添加静态资源映射配置
    @Bean
    public WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addResourceHandlers(ResourceHandlerRegistry registry) {
                // 配置上传文件的访问路径
                registry.addResourceHandler("/uploads/**")
                        .addResourceLocations("file:uploads/");
            }
        };
    }

    // 添加CommandLineRunner来初始化测试数据
    @Bean
    public CommandLineRunner initData(ArticleRepository articleRepository, UserRepository userRepository) {
        return args -> {
            // 检查是否已有文章数据
            if (articleRepository.count() == 0) {
                // 创建一个测试用户
                User testUser = new User();
                testUser.setUsername("test");
                testUser.setPhone("13512341234");
                testUser.setPassword(passwordEncoder().encode("123456"));
                testUser.setAvatar("default_avatar.png");
                testUser.setIntroduction("植物爱好者");
                testUser.setGender("男");
                testUser.setCreatedAt(LocalDateTime.now());
                testUser.setUpdatedAt(LocalDateTime.now());
                userRepository.save(testUser);

                // 创建测试文章
                Article article1 = new Article();
                article1.setTitle("室内观叶植物养护大全");
                article1.setContent("室内观叶植物不仅能够美化环境，还能净化空气。本文将为您介绍常见室内观叶植物的养护方法。66666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666");
                article1.setAuthorId(testUser.getId());
                article1.setCreate_time(LocalDateTime.now());
                article1.setLikes(30);
                article1.setViews(180);

                Article article2 = new Article();
                article2.setTitle("多肉植物品种推荐");
                article2.setContent("多肉植物凭借其萌萌的外表和低养护需求，成为了越来越多人的选择。");
                article2.setAuthorId(testUser.getId());
                article2.setCreate_time(LocalDateTime.now());
                article2.setLikes(45);
                article2.setViews(230);

                // 保存文章
                articleRepository.save(article1);
                articleRepository.save(article2);

                System.out.println("测试文章数据已创建成功！");
            }
        };
    }
}