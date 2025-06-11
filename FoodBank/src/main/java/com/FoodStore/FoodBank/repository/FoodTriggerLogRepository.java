package com.FoodStore.FoodBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FoodStore.FoodBank.entity.FoodTriggerLog;

public interface FoodTriggerLogRepository extends JpaRepository<FoodTriggerLog, Long> {
    // Custom queries can be added here if needed
}