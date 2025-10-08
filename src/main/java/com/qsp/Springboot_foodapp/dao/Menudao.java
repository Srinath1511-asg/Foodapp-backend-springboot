package com.qsp.Springboot_foodapp.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PutMapping;

import com.qsp.Springboot_foodapp.dto.Menu;
import com.qsp.Springboot_foodapp.repo.MenuRepo;
import com.qsp.Springboot_foodapp.repo.UserRepo;

@Repository
public class Menudao {
	
	@Autowired
	private MenuRepo menuRepo;
	
	public Menu saveMenu(Menu menu) {
		return menuRepo.save(menu);
	}
	
	public Menu fetchbyid(int id) {
		Optional<Menu> menu=menuRepo.findById(id);
		if(menu.isPresent()) {
		return menuRepo.findById(id).get();
	}
		else {
			return null;
		}
	}

	public Menu updateBoth(int id,Menu menu) {
		menu.setMenuId(id);
		menu.setProducts(menu.getProducts());
		return menuRepo.save(menu);
		
	}
	
	public Menu deleteMenu(int id)
	{
		Menu menu=menuRepo.findById(id).get();
	menuRepo.delete(menu);
	return menu;
	}
}
