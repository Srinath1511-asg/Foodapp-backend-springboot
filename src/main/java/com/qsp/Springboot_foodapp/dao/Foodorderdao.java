package com.qsp.Springboot_foodapp.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.Springboot_foodapp.dto.Foodorder;
import com.qsp.Springboot_foodapp.repo.FoodorderRepo;
@Repository
public class Foodorderdao {
	
	
	@Autowired
	private FoodorderRepo foodorderRepo;
	
	public Foodorder saveFoodorder(Foodorder foodorder) {
		return foodorderRepo.save(foodorder);
	}

}
