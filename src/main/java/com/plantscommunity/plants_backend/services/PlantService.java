package com.plantscommunity.plants_backend.services;

import com.plantscommunity.plants_backend.entity.Plant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PlantService {
    Page<Plant> getAllPlants(Pageable pageable);
    Optional<Plant> getPlantById(Long id);
    Plant savePlant(Plant plant);
    List<Plant> getPlantsUpdatedAfter(LocalDateTime since);
}