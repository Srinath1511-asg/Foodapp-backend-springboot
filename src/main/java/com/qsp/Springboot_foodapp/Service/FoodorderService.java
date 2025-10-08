package com.qsp.Springboot_foodapp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.qsp.Springboot_foodapp.dao.Foodorderdao;
import com.qsp.Springboot_foodapp.dto.Foodorder;
import com.qsp.Springboot_foodapp.dto.Item;
import com.qsp.Springboot_foodapp.util.ResponceStructure;

@Service
public class FoodorderService {
	
	@Autowired
	private Foodorderdao  foodorderdao;
	
	public ResponceStructure<Foodorder> saveFoodorder(Foodorder foodorder) {
		ResponceStructure<Foodorder> responceStructure=new ResponceStructure<Foodorder>();
		responceStructure.setStatus(HttpStatus.CREATED.value());
		responceStructure.setMessage("successfully inserted ");
		responceStructure.setData(foodorderdao.saveFoodorder(foodorder));
		List<Item> list=foodorder.getItems();
		double Totalprice=0;
		for (Item item : list) {
			Totalprice=Totalprice+ item.getItemPrice()*item.getItemQuanity();
			
			
			
		}
		foodorder.setTotalPrice(Totalprice);
	return responceStructure;
	}

}
