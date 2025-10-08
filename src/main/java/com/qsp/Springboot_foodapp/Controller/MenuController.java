package com.qsp.Springboot_foodapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.Springboot_foodapp.Service.MenuService;
import com.qsp.Springboot_foodapp.dto.Menu;
import com.qsp.Springboot_foodapp.util.ResponceStructure;

@RestController
public class MenuController {
	
	@Autowired
	private MenuService menuService;
	@PostMapping("/saveMenu")
	public ResponseEntity<ResponceStructure<Menu>> saveMenu(@RequestBody Menu menu) {
		return menuService.saveMenu(menu);
	}
	@GetMapping("/getMenu")
	
	public ResponseEntity<ResponceStructure<Menu>> fetchMenu(@RequestParam int id){
		return menuService.fetchbyid(id);
	}
	@PutMapping("/updateMenu")
	public Menu updateBoth(@RequestParam int id,@RequestBody Menu menu) {
		return menuService.updateBoth(id, menu);
	}
	
	@DeleteMapping("/deleteMenu")
		public ResponceStructure<Menu> deleteMenu(@RequestParam int id) {
			return menuService.deleteMenu(id);
		}
	}

