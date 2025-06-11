package com.FoodStore.FoodBank.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Food {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Food_Id;
	private String Food_Name;
	private String Food_Quantity;
	private String Food_Store_Date;
	
	public int getFood_Id() {
		return Food_Id;
	}
	public void setFood_Id(int food_Id) {
		Food_Id = food_Id;
	}
	public String getFood_Name() {
		return Food_Name;
	}
	public void setFood_Name(String food_Name) {
		Food_Name = food_Name;
	}
	public String getFood_Quantity() {
		return Food_Quantity;
	}
	public void setFood_Quantity(String food_Quantity) {
		Food_Quantity = food_Quantity;
	}
	public String getFood_Store_Date() {
		return Food_Store_Date;
	}
	public void setFood_Store_Date(String food_Store_Date) {
		Food_Store_Date = food_Store_Date;
	}
	public Food() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Food(int food_Id, String food_Name, String food_Quantity, String food_Store_Date) {
		super();
		Food_Id = food_Id;
		Food_Name = food_Name;
		Food_Quantity = food_Quantity;
		Food_Store_Date = food_Store_Date;
	}
	

}
