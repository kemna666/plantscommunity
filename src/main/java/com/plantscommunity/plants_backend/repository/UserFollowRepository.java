package com.plantscommunity.plants_backend.repository;


import com.plantscommunity.plants_backend.entity.UserFollow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

//用户点击关注的服务接口
@Repository
public interface UserFollowRepository extends JpaRepository<UserFollow, Long> {
    // 检查是否存在关注记录
    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);

    // 根据粉丝ID和被关注者ID删除关注记录
    void deleteByFollowerIdAndFollowingId(Long followerId, Long followingId);

    // 根据被关注者ID查询粉丝ID列表
    @Query("SELECT uf.followerId FROM UserFollow uf WHERE uf.followingId = :userId")
    List<Long> findFollowerIdsByFollowingId(Long userId);

    // 根据粉丝ID查询被关注者ID列表
    @Query("SELECT uf.followingId FROM UserFollow uf WHERE uf.followerId = :userId")
    List<Long> findFollowingIdsByFollowerId(Long userId);

    // 根据被关注者ID统计粉丝数量
    int countByFollowingId(Long userId);

    // 根据粉丝ID统计关注数量
    int countByFollowerId(Long userId);

    // 分页查询用户关注的用户列表
    @Query("SELECT uf FROM UserFollow uf WHERE uf.followerId = :userId ORDER BY uf.createdAt DESC")
    List<UserFollow> findByFollowerIdOrderByCreatedAtDesc(Long userId, org.springframework.data.domain.Pageable pageable);

    // 分页查询用户的粉丝列表
    @Query("SELECT uf FROM UserFollow uf WHERE uf.followingId = :userId ORDER BY uf.createdAt DESC")
    List<UserFollow> findByFollowingIdOrderByCreatedAtDesc(Long userId, org.springframework.data.domain.Pageable pageable);


}
