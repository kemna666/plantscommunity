package com.plantscommunity.plants_backend.services;

import com.plantscommunity.plants_backend.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {
    // 基本CRUD操作
    User save(User user);
    User findById(Long id);
    List<User> findAll();
    void deleteById(Long id);
    boolean existsByPhone(String phone);
    
    // 自定义操作
    User getUserByPhone(String phone);
    boolean updateUserAvatar(Long id, String avatar);
    boolean updateUserIntroduction(Long id, String introduction);
    boolean updateUserGender(Long id, String gender);
    
    // 获取用户关注数和粉丝数
    int getUserFollowingCount(Long userId);
    int getUserFollowerCount(Long userId);
    
    // 获取用户收藏的植物数量
    int getUserCollectedPlantsCount(Long userId);
    
    // 获取用户收到的点赞数量
    int getUserReceivedLikesCount(Long userId);
}