package com.FoodStore.FoodBank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FoodStore.FoodBank.entity.MyFoodList;
import com.FoodStore.FoodBank.repository.MyFoodRepository;

@Service
public class MyFoodServiceList {
	@Autowired
	private MyFoodRepository myfood;
	
	public void saveMyFoods(MyFoodList food) {
		myfood.save(food);
	}
	
	public List<MyFoodList>getALLMyFoods(){
		return myfood.findAll();
	}
	
	public void deleteById(int food_Id) {
		myfood.deleteById(food_Id);
	}

}
