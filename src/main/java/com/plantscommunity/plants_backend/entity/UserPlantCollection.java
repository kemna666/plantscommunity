package com.plantscommunity.plants_backend.entity;


import jakarta.persistence.*;
import org.gradle.internal.impldep.com.fasterxml.jackson.annotation.JsonFormat;
import org.gradle.internal.impldep.com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.gradle.internal.impldep.com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_plant_collection")
public class UserPlantCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "plant_name")
    private String plantName;
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "plant_id",columnDefinition = "UUID")
    private String plantId;

    @Column(name = "collected_time")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectedAt;



    //GET & SET、
    public UserPlantCollection() {
        this.collectedAt = LocalDateTime.now();
    }

    public UserPlantCollection(Long userId, String plantId) {
        this.userId = userId;
        this.plantId = plantId;
        this.collectedAt = LocalDateTime.now();
    }

    // getter和setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPlantId() {
        return plantId;
    }

    public void setPlantId(String plantId) {
        this.plantId = plantId;
    }

    public LocalDateTime getCollectedAt() {
        return collectedAt;
    }

    public void setCollectedAt(LocalDateTime collectedAt) {
        this.collectedAt = collectedAt;
    }
    public String getPlantName() {
        return plantName;
    }
    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }
}
