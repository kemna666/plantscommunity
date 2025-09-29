package com.plantscommunity.plants_backend.impls;

import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.repository.UserRepository;
import com.plantscommunity.plants_backend.services.ArticleLikeService;
import com.plantscommunity.plants_backend.services.UserFollowService;
import com.plantscommunity.plants_backend.services.UserPlantCollectionService;
import com.plantscommunity.plants_backend.services.UserService;
import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {
    
    @Resource
    private UserRepository userRepository;
    
    @Resource
    private UserFollowService userFollowService;
    
    @Resource
    private UserPlantCollectionService userPlantCollectionService;
    
    @Resource
    private ArticleLikeService articleLikeService;
    @Override
    public User getUserByPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            return null;
        }
        // 使用JPA Repository中提供的findByPhone方法进行高效查询
        return userRepository.findByPhone(phone);
    }
    
    @Override
    @Transactional
    public boolean updateUserAvatar(Long userId, String avatarUrl) {
        if (userId == null || avatarUrl == null || avatarUrl.isEmpty()) {
            return false;
        }
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            user.setAvatar(avatarUrl);
            userRepository.save(user);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean updateUserIntroduction(Long userId, String introduction) {
        if (userId == null) {
            return false;
        }
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            user.setIntroduction(introduction);
            userRepository.save(user);
            return true;
        }
        return false;
    }
    
    @Override
    @Transactional
    public boolean updateUserGender(Long userId, String gender) {
        if (userId == null || gender == null || gender.isEmpty()) {
            return false;
        }
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            user.setGender(gender);
            userRepository.save(user);
            return true;
        }
        return false;
    }
    
    @Override
    public User save(User user) {
        if (user.getCreatedAt() == null) {
            user.setCreatedAt(LocalDateTime.now());
        }
        if (user.getUpdatedAt() == null) {
            user.setUpdatedAt(LocalDateTime.now());
        }
        return userRepository.save(user);
    }
    
    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
    
    @Override
    public boolean existsByPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return getUserByPhone(phone) != null;
    }
    
    @Override
    public int getUserFollowingCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        return userFollowService.getUserFollowingCount(userId);
    }
    
    @Override
    public int getUserFollowerCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        return userFollowService.getUserFollowerCount(userId);
    }
    
    @Override
    public int getUserCollectedPlantsCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        return userPlantCollectionService.getUserCollectedPlantsCount(userId);
    }
    
    @Override
    public int getUserReceivedLikesCount(Long userId) {
        if (userId == null) {
            return 0;
        }
        return articleLikeService.getUserReceivedLikesCount(userId);
    }
}