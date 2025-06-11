package com.FoodStore.FoodBank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FoodStore.FoodBank.entity.Food;
import com.FoodStore.FoodBank.repository.FoodRepository;

@Service
public class FoodService {
	@Autowired
	private FoodRepository fRepo;
	public void save(Food f) { //to save obj in db
		fRepo.save(f);
	}
	
	public List<Food>getAllFood(){
		return fRepo.findAll();
	}
	
	public Food getFoodById(int food_Id) {
		return fRepo.findById(food_Id).get();
	}
	
	public void deleteById (int food_Id) {
		fRepo.deleteById(food_Id);
	}

}
