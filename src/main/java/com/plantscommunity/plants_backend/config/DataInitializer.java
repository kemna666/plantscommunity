package com.plantscommunity.plants_backend.config;

import com.plantscommunity.plants_backend.entity.Plant;
import com.plantscommunity.plants_backend.repository.PlantRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer {
    
    @Resource
    private PlantRepository plantRepository;
    
    @PostConstruct
    public void init() {
        // 检查是否已有数据
        if (plantRepository.count() == 0) {
            // 创建示例植物数据
            List<Plant> plants = new ArrayList<>();
            
            Plant plant1 = new Plant();
            plant1.setCommonName("银杏");
            plant1.setScientificName("Ginkgo biloba");
            plant1.setFamily("银杏科");
            plant1.setFamilyCommonName("银杏科");
            plant1.setGenus("银杏属");
            plant1.setImageUrl("https://example.com/yinxing.jpg");
            plant1.setProtectionLevel("一级");
            plant1.setCharacteristics("落叶乔木，叶扇形，种子可食用");
            plant1.setCreatedAt(LocalDateTime.now().minusDays(10));
            plant1.setUpdatedAt(LocalDateTime.now().minusDays(10));
            
            Plant plant2 = new Plant();
            plant2.setCommonName("水杉");
            plant2.setScientificName("Metasequoia glyptostroboides");
            plant2.setFamily("杉科");
            plant2.setFamilyCommonName("杉科");
            plant2.setGenus("水杉属");
            plant2.setImageUrl("https://example.com/shuishan.jpg");
            plant2.setProtectionLevel("一级");
            plant2.setCharacteristics("落叶乔木，叶线形，球果下垂");
            plant2.setCreatedAt(LocalDateTime.now().minusDays(8));
            plant2.setUpdatedAt(LocalDateTime.now().minusDays(8));
            
            Plant plant3 = new Plant();
            plant3.setCommonName("珙桐");
            plant3.setScientificName("Davidia involucrata");
            plant3.setFamily("蓝果树科");
            plant3.setFamilyCommonName("蓝果树科");
            plant3.setGenus("珙桐属");
            plant3.setImageUrl("https://example.com/gongtong.jpg");
            plant3.setProtectionLevel("一级");
            plant3.setCharacteristics("落叶乔木，花序具白色苞片，形似鸽子");
            plant3.setCreatedAt(LocalDateTime.now().minusDays(5));
            plant3.setUpdatedAt(LocalDateTime.now().minusDays(5));
            
            plants.add(plant1);
            plants.add(plant2);
            plants.add(plant3);
            
            plantRepository.saveAll(plants);
        }
    }
}