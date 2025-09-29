package com.plantscommunity.plants_backend.services;


import com.plantscommunity.plants_backend.entity.UserFollow;

import java.util.List;

/**
 * 用户关注服务接口
 */
public interface UserFollowService {
    // 关注用户
    boolean followUser(Long followerId, Long followingId);
    
    // 取消关注用户
    boolean unfollowUser(Long followerId, Long followingId);
    
    // 检查用户是否已关注另一个用户
    boolean isFollowing(Long followerId, Long followingId);
    
    // 获取用户的粉丝ID列表
    List<Long> getUserFollowers(Long userId);
    
    // 获取用户关注的用户ID列表
    List<Long> getUserFollowing(Long userId);
    
    // 获取用户的粉丝数量
    int getUserFollowerCount(Long userId);
    
    // 获取用户关注的数量
    int getUserFollowingCount(Long userId);
    
    // 获取用户关注的用户列表（分页）
    List<UserFollow> getFollowings(Long userId, int page, int pageSize);
    
    // 获取用户的粉丝列表（分页）
    List<UserFollow> getFollowers(Long userId, int page, int pageSize);
    
    // 基本CRUD方法
    boolean save(UserFollow userFollow);
    
    UserFollow findById(Long id);
    
    List<UserFollow> findAll();
    
    boolean deleteById(Long id);
    
    // 检查是否存在关注记录
    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);
    
    // 统计数量
    int countByFollowerId(Long followerId);
    
    int countByFollowingId(Long followingId);
    
    // 获取用户的粉丝数量（用于Controller）
    long getFollowersCount(Long userId);
    
    // 获取用户关注的数量（用于Controller）
    long getFollowingsCount(Long userId);
}