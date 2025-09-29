package com.plantscommunity.plants_backend.repository;

import com.plantscommunity.plants_backend.entity.Plant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PlantRepository extends JpaRepository<Plant, Long> {
    Page<Plant> findAllByOrderByCreatedAtDesc(Pageable pageable);
    
    @Query("SELECT p FROM Plant p WHERE p.updatedAt > ?1 ORDER BY p.updatedAt DESC")
    List<Plant> findPlantsUpdatedAfter(LocalDateTime since);
}