package com.FoodStore.FoodBank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FoodStore.FoodBank.entity.Food;

@Repository
public interface FoodRepository extends JpaRepository<Food,Integer>{ //food id is integer type

}
