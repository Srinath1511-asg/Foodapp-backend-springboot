package com.qsp.Springboot_foodapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.Springboot_foodapp.Service.FoodorderService;
import com.qsp.Springboot_foodapp.dto.Foodorder;
import com.qsp.Springboot_foodapp.util.ResponceStructure;

@RestController
public class FoodorderController {
	
	@Autowired
	private FoodorderService foodorderService;
	
	@PostMapping("/saveFoodorder")
	public ResponceStructure<Foodorder> saveFoodorder(@RequestBody Foodorder foodorder) {
		return foodorderService.saveFoodorder(foodorder);
	}

}
