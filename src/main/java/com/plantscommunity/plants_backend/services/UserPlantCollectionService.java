package com.plantscommunity.plants_backend.services;

import java.util.List;

public interface UserPlantCollectionService {
    
    // 收藏植物
    boolean collectPlant(Long userId, String plantId);
    
    // 取消收藏植物
    boolean uncollectPlant(Long userId, String plantId);
    
    // 检查用户是否收藏了植物
    boolean isPlantCollected(Long userId, String plantId);
    
    // 检查用户是否收藏了植物（通过植物数据库ID）
    boolean isPlantCollectedByUser(Long userId, String plantId);

    // 获取用户收藏的所有植物ID
    List<String> getUserCollectedPlantIds(Long userId);
    
    // 获取用户收藏的植物数量
    int getUserCollectedPlantsCount(Long userId);
}