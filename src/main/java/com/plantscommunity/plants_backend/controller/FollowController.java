package com.plantscommunity.plants_backend.controller;


import com.plantscommunity.plants_backend.entity.UserFollow;
import com.plantscommunity.plants_backend.services.UserFollowService;
import com.plantscommunity.plants_backend.utils.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users/{id}")
public class FollowController {

    @Resource
    private UserFollowService followService;

    @PostMapping("/follow")
    public Result followUser(@PathVariable Long id, @RequestParam Long followerId) {
        if (id == null || followerId == null) {
            return Result.error(400, "User ID and follower ID are required");
        }
        boolean success = followService.followUser(followerId, id);
        if (success) {
            return Result.success();
        } else {
            return Result.error(500, "Failed to follow user");
        }
    }

    @DeleteMapping("/follow")
    public Result unfollowUser(@PathVariable Long id, @RequestParam Long followerId) {
        if (id == null || followerId == null) {
            return Result.error(400, "User ID and follower ID are required");
        }
        boolean success = followService.unfollowUser(followerId, id);
        if (success) {
            return Result.success();
        } else {
            return Result.error(500, "Failed to unfollow user");
        }
    }

    @GetMapping("/followings")
    public Result getFollowings(@PathVariable Long id,
                                          @RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "20") int pageSize) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        if (page < 1 || pageSize < 1) {
            return Result.error(400, "Invalid page or pageSize");
        }
        List<UserFollow> followings = followService.getFollowings(id, page, pageSize);
        return Result.success(followings);
    }

    @GetMapping("/followers")
    public Result getFollowers(@PathVariable Long id,
                                         @RequestParam(defaultValue = "1") int page,
                                         @RequestParam(defaultValue = "20") int pageSize) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        if (page < 1 || pageSize < 1) {
            return Result.error(400, "Invalid page or pageSize");
        }
        List<UserFollow> followers = followService.getFollowers(id, page, pageSize);
        return Result.success(followers);
    }

    @GetMapping("/followers/count")
    public Result getFollowersCount(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        long count = followService.getFollowersCount(id);
        return Result.success(count);
    }

    @GetMapping("/followings/count")
    public Result getFollowingsCount(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "User ID is required");
        }
        long count = followService.getFollowingsCount(id);
        return Result.success(count);
    }

    @GetMapping("/isFollowing")
    public Result isFollowing(@PathVariable Long id, @RequestParam Long followerId) {
        if (id == null || followerId == null) {
            return Result.error(400, "User ID and follower ID are required");
        }
        boolean isFollowing = followService.isFollowing(followerId, id);
        return Result.success(isFollowing);
    }
}