package com.plantscommunity.plants_backend.repository;

import com.plantscommunity.plants_backend.entity.User;
import com.plantscommunity.plants_backend.entity.UserPlantCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserPlantCollectionRepository extends JpaRepository<UserPlantCollection, Long> {
    //已知ID查看其拥有的所有植物
    List<UserPlantCollection> findAllByUserId(Long userId);

    //查看某用户是否已经收藏某植物
    Optional<UserPlantCollection> findByUserIdAndPlantId(Long userId, String plantId);

    //删除某用户对某植物的收藏
    @Modifying
    @Query("DELETE FROM UserPlantCollection u WHERE u.userId = ?1 AND u.plantId = ?2")
    void deleteByUserAndPlant(Long userId, String plantId);
    //获取用户收藏了多少植物
    @Query("SELECT COUNT(u) FROM UserPlantCollection u WHERE u.userId = ?1")
    int countByUserId(Long userId);
    //获取某用户收藏的植物ID列表
    @Query("SELECT u.plantId FROM UserPlantCollection u WHERE u.userId = ?1")
    List<String> findPlantByUserId(Long userId);
}