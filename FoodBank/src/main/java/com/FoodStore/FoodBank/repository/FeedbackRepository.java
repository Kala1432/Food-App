package com.FoodStore.FoodBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FoodStore.FoodBank.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
}
