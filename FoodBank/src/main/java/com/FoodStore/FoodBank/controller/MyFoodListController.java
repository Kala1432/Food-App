package com.FoodStore.FoodBank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.FoodStore.FoodBank.service.MyFoodServiceList;

@Controller
public class MyFoodListController {
	
	@Autowired
	private MyFoodServiceList service;
	
	@RequestMapping("/deleteMyList/{food_Id}")
	public String deleteMyList(@PathVariable("food_Id")int food_Id) {
		service.deleteById(food_Id);
		return "redirect:/my_foods";
	}
}
