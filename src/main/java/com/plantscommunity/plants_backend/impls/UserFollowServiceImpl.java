package com.plantscommunity.plants_backend.impls;


import com.plantscommunity.plants_backend.entity.UserFollow;
import com.plantscommunity.plants_backend.repository.UserFollowRepository;
import com.plantscommunity.plants_backend.services.UserFollowService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户关注服务实现类
 */
@Service
@Transactional
public class UserFollowServiceImpl implements UserFollowService {

    @Resource
    private UserFollowRepository userFollowRepository;
    
    @Override
    public boolean followUser(Long followerId, Long followingId) {
        // 检查是否已经关注
        if (isFollowing(followerId, followingId)) {
            return false;
        }

        UserFollow userFollow = new UserFollow();
        userFollow.setFollowerId(followerId);
        userFollow.setFollowingId(followingId);
        userFollow.setCreatedAt(LocalDateTime.now());

        return save(userFollow);
    }

    @Override
    public boolean unfollowUser(Long followerId, Long followingId) {
        if (!isFollowing(followerId, followingId)) {
            return false;
        }

        userFollowRepository.deleteByFollowerIdAndFollowingId(followerId, followingId);
        return true;
    }

    @Override
    public boolean isFollowing(Long followerId, Long followingId) {
        return userFollowRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }

    @Override
    public List<Long> getUserFollowers(Long userId) {
        return userFollowRepository.findFollowerIdsByFollowingId(userId);
    }

    @Override
    public List<Long> getUserFollowing(Long userId) {
        return userFollowRepository.findFollowingIdsByFollowerId(userId);
    }

    @Override
    public int getUserFollowerCount(Long userId) {
        return userFollowRepository.countByFollowingId(userId);
    }

    @Override
    public int getUserFollowingCount(Long userId) {
        return userFollowRepository.countByFollowerId(userId);
    }

    @Override
    public List<UserFollow> getFollowings(Long userId, int page, int pageSize) {
        // 转换为0-based页码
        int zeroBasedPage = page > 0 ? page - 1 : 0;
        PageRequest pageable = PageRequest.of(zeroBasedPage, pageSize);
        return userFollowRepository.findByFollowerIdOrderByCreatedAtDesc(userId, pageable);
    }

    @Override
    public List<UserFollow> getFollowers(Long userId, int page, int pageSize) {
        // 转换为0-based页码
        int zeroBasedPage = page > 0 ? page - 1 : 0;
        PageRequest pageable = PageRequest.of(zeroBasedPage, pageSize);
        return userFollowRepository.findByFollowingIdOrderByCreatedAtDesc(userId, pageable);
    }

    @Override
    public long getFollowersCount(Long userId) {
        return userFollowRepository.countByFollowingId(userId);
    }

    @Override
    public long getFollowingsCount(Long userId) {
        return userFollowRepository.countByFollowerId(userId);
    }

    // 基本CRUD方法实现
    @Override
    public boolean save(UserFollow userFollow) {
        userFollowRepository.save(userFollow);
        return true;
    }

    @Override
    public UserFollow findById(Long id) {
        return userFollowRepository.findById(id).orElse(null);
    }

    @Override
    public List<UserFollow> findAll() {
        return userFollowRepository.findAll();
    }

    @Override
    public boolean deleteById(Long id) {
        userFollowRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId) {
        return userFollowRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }

    @Override
    public int countByFollowerId(Long followerId) {
        return userFollowRepository.countByFollowerId(followerId);
    }

    @Override
    public int countByFollowingId(Long followingId) {
        return userFollowRepository.countByFollowingId(followingId);
    }
}