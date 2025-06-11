package com.FoodStore.FoodBank.service;

import com.FoodStore.FoodBank.entity.FoodTriggerLog;
import com.FoodStore.FoodBank.repository.FoodTriggerLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TriggerLogService {

    @Autowired
    private FoodTriggerLogRepository triggerLogRepository;

    public List<FoodTriggerLog> getAllLogs() {
        return triggerLogRepository.findAll();  // Fetches all the trigger logs from the database
    }
}
