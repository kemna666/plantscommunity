package com.plantscommunity.plants_backend.controller;

import com.plantscommunity.plants_backend.dto.PlantDTO;
import com.plantscommunity.plants_backend.entity.Plant;
import com.plantscommunity.plants_backend.services.PlantService;
import com.plantscommunity.plants_backend.services.UserPlantCollectionService;
import com.plantscommunity.plants_backend.utils.JwtUtils;
import com.plantscommunity.plants_backend.utils.Result;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/plants")
public class PlantController {

    @Resource
    private PlantService plantService;
    
    @Resource
    private UserPlantCollectionService userPlantCollectionService;
    
    @Resource
    private JwtUtils jwtUtils;

    /**
     * 获取植物列表（支持分页和排序）
     */
    @GetMapping
    public Result getPlants(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort,
            HttpServletRequest request) {
        
        try {
            // 解析排序参数
            String[] sortParams = sort.split(",");
            Sort sortOrder = sortParams.length > 1 && "desc".equals(sortParams[1]) ? 
                Sort.by(Sort.Direction.DESC, sortParams[0]) : 
                Sort.by(Sort.Direction.ASC, sortParams[0]);
            
            // 创建分页对象
            Pageable pageable = PageRequest.of(page - 1, size, sortOrder);
            
            // 获取植物数据
            Page<Plant> plantsPage = plantService.getAllPlants(pageable);
            
            // 转换为PlantDTO列表
            List<PlantDTO> plantDTOs = plantsPage.getContent().stream().map(plant -> {
                PlantDTO dto = new PlantDTO();
                dto.setId(plant.getId());
                dto.setCommon_name(plant.getCommonName());
                dto.setScientific_name(plant.getScientificName());
                dto.setFamily(plant.getFamily());
                dto.setFamily_common_name(plant.getFamilyCommonName());
                dto.setGenus(plant.getGenus());
                dto.setImage_url(plant.getImageUrl());
                dto.setProtection_level(plant.getProtectionLevel());
                dto.setCharacteristics(plant.getCharacteristics());
                dto.setCreated_at(plant.getCreatedAt());
                dto.setUpdated_at(plant.getUpdatedAt());
                
                // 检查当前用户是否已收藏该植物
                Long userId = getCurrentUserId(request);
                if (userId != null) {
                    boolean isCollected = userPlantCollectionService.isPlantCollectedByUser(userId, plant.getId().toString());
                    dto.setCollected(isCollected);
                } else {
                    dto.setCollected(false);
                }
                
                return dto;
            }).collect(Collectors.toList());
            
            // 构造分页信息
            Result.PageInfo pageInfo = new Result.PageInfo();
            pageInfo.setNumber(page);
            pageInfo.setSize(size);
            pageInfo.setTotalElements(plantsPage.getTotalElements());
            pageInfo.setTotalPages(plantsPage.getTotalPages());
            
            // 构造响应数据
            Map<String, Object> data = new HashMap<>();
            data.put("content", plantDTOs);
            data.put("page", pageInfo);
            
            return Result.success(data);
        } catch (Exception e) {
            return Result.error(500, "获取植物列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取植物详情
     */
    @GetMapping("/{id}")
    public Result getPlantById(@PathVariable Long id, HttpServletRequest request) {
        try {
            // 获取植物详情
            Plant plant = plantService.getPlantById(id).orElse(null);
            if (plant == null) {
                return Result.error(404, "植物不存在");
            }
            
            // 转换为PlantDTO
            PlantDTO dto = new PlantDTO();
            dto.setId(plant.getId());
            dto.setCommon_name(plant.getCommonName());
            dto.setScientific_name(plant.getScientificName());
            dto.setFamily(plant.getFamily());
            dto.setFamily_common_name(plant.getFamilyCommonName());
            dto.setGenus(plant.getGenus());
            dto.setImage_url(plant.getImageUrl());
            dto.setProtection_level(plant.getProtectionLevel());
            dto.setCharacteristics(plant.getCharacteristics());
            dto.setCreated_at(plant.getCreatedAt());
            dto.setUpdated_at(plant.getUpdatedAt());
            
            // 检查当前用户是否已收藏该植物
            Long userId = getCurrentUserId(request);
            if (userId != null) {
                boolean isCollected = userPlantCollectionService.isPlantCollectedByUser(userId, plant.getId().toString());
                dto.setCollected(isCollected);
            } else {
                dto.setCollected(false);
            }
            
            return Result.success(dto);
        } catch (Exception e) {
            return Result.error(500, "获取植物详情失败: " + e.getMessage());
        }
    }

    /**
     * 获取更新的植物列表（增量更新）
     */
    @GetMapping("/updated")
    public Result getUpdatedPlants(@RequestParam String since) {
        try {
            // 解析时间戳
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime sinceTime = LocalDateTime.parse(since, formatter);
            
            // 获取更新的植物数据
            List<Plant> updatedPlants = plantService.getPlantsUpdatedAfter(sinceTime);
            
            // 转换为PlantDTO列表
            List<PlantDTO> plantDTOs = updatedPlants.stream().map(plant -> {
                PlantDTO dto = new PlantDTO();
                dto.setId(plant.getId());
                dto.setCommon_name(plant.getCommonName());
                dto.setScientific_name(plant.getScientificName());
                dto.setFamily(plant.getFamily());
                dto.setFamily_common_name(plant.getFamilyCommonName());
                dto.setGenus(plant.getGenus());
                dto.setImage_url(plant.getImageUrl());
                dto.setProtection_level(plant.getProtectionLevel());
                dto.setCharacteristics(plant.getCharacteristics());
                dto.setCreated_at(plant.getCreatedAt());
                dto.setUpdated_at(plant.getUpdatedAt());
                dto.setCollected(false); // 增量更新不包含收藏状态
                return dto;
            }).collect(Collectors.toList());
            
            return Result.success(plantDTOs);
        } catch (Exception e) {
            return Result.error(500, "获取更新的植物列表失败: " + e.getMessage());
        }
    }

    /**
     * 从JWT token中获取当前用户ID
     */
    private Long getCurrentUserId(HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
                String phone = jwtUtils.getUsernameFromToken(token);
                // 在实际应用中，你可能需要通过phone查询用户ID
                // 这里简化处理，返回一个默认值
                return 1L; // 示例用户ID
            }
        } catch (Exception e) {
            // 解析token失败，返回null
        }
        return null;
    }
}