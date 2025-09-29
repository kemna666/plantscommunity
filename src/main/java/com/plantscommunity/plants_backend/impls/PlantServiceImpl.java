package com.plantscommunity.plants_backend.impls;

import com.plantscommunity.plants_backend.entity.Plant;
import com.plantscommunity.plants_backend.repository.PlantRepository;
import com.plantscommunity.plants_backend.services.PlantService;
import jakarta.annotation.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PlantServiceImpl implements PlantService {
    
    @Resource
    private PlantRepository plantRepository;

    @Override
    public Page<Plant> getAllPlants(Pageable pageable) {
        return plantRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    @Override
    public Optional<Plant> getPlantById(Long id) {
        return plantRepository.findById(id);
    }

    @Override
    public Plant savePlant(Plant plant) {
        return plantRepository.save(plant);
    }

    @Override
    public List<Plant> getPlantsUpdatedAfter(LocalDateTime since) {
        return plantRepository.findPlantsUpdatedAfter(since);
    }
}