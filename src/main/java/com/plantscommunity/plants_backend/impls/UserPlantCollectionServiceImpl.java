package com.plantscommunity.plants_backend.impls;


import com.plantscommunity.plants_backend.entity.UserPlantCollection;
import com.plantscommunity.plants_backend.repository.UserPlantCollectionRepository;
import com.plantscommunity.plants_backend.services.UserPlantCollectionService;
import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserPlantCollectionServiceImpl implements UserPlantCollectionService {
    
    @Resource
    private UserPlantCollectionRepository userPlantCollectionRepository;
    
    @Override
    @Transactional
    public boolean collectPlant(Long userId, String plantId) {
        if (userId == null || plantId == null) {
            return false;
        }
        
        // 检查是否已经收藏
        if (isPlantCollected(userId, plantId)) {
            return true; // 已经收藏，返回成功
        }
        
        UserPlantCollection collection = new UserPlantCollection(userId, plantId);
        userPlantCollectionRepository.save(collection);
        return true;
    }
    
    @Override
    @Transactional
    public boolean uncollectPlant(Long userId, String plantId) {
        if (userId == null || plantId == null) {
            return false;
        }
        
        // 检查是否已经收藏
        if (!isPlantCollected(userId, plantId)) {
            return true; // 未收藏，返回成功
        }try {
            userPlantCollectionRepository.deleteByUserAndPlant(userId, plantId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    @Override
    public boolean isPlantCollected(Long userId, String plantId) {
        if (userId == null || plantId == null) {
            return false;
        }
        
        Optional<UserPlantCollection> collection = userPlantCollectionRepository.findByUserIdAndPlantId(userId, plantId);
        return collection.isPresent();
    }
    
    @Override
    public boolean isPlantCollectedByUser(Long userId, String plantId) {
        return isPlantCollected(userId, plantId);
    }
    
    @Override
    public List<String> getUserCollectedPlantIds(Long userId) {
        if (userId == null) {
            return List.of();
        }
        
        return userPlantCollectionRepository.findPlantByUserId(userId);
    }
    
    @Override
    public int getUserCollectedPlantsCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        
        return userPlantCollectionRepository.countByUserId(userId);
    }
}