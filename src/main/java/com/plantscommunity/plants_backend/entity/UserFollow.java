package com.plantscommunity.plants_backend.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;


//需求性存疑


@Entity
@Table(name = "user_follows")
public class UserFollow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "follower_id")
    private Long followerId; // 关注者

    @Column(name = "following_id")
    private Long followingId; // 被关注者

    @Column(name = "followed_time")
    private LocalDateTime createdAt;





    //GET SET
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getFollowerId() {
        return followerId;
    }
    public void setFollowerId(Long followerId) {
        this.followerId = followerId;
    }
    public Long getFollowingId() {
        return followingId;
    }
    public void setFollowingId(Long followingId) {
        this.followingId = followingId;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
