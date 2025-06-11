package com.FoodStore.FoodBank.repository;

import com.FoodStore.FoodBank.entity.Contributor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContributorRepository extends JpaRepository<Contributor, Long> {
    Contributor findByName(String name); // Optional custom method
}
