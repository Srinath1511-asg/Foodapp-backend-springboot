package com.qsp.Springboot_foodapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.Springboot_foodapp.Exception.MenuIdNotFound;
import com.qsp.Springboot_foodapp.dao.Menudao;
import com.qsp.Springboot_foodapp.dto.Menu;
import com.qsp.Springboot_foodapp.dto.User;
import com.qsp.Springboot_foodapp.util.ResponceStructure;
@Service
public class MenuService {
	
	private static final Exception MenuIdNotFound = null;
	@Autowired
	private Menudao menudao;
	
	public ResponseEntity<ResponceStructure<Menu>> saveMenu(Menu menu) {
		ResponceStructure<Menu> responceStructure=new ResponceStructure<>();
		responceStructure.setStatus(HttpStatus.CREATED.value());
		responceStructure.setMessage("successfully inserted");
		responceStructure.setData(menudao.saveMenu(menu));
		return new ResponseEntity<ResponceStructure<Menu>>(responceStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponceStructure<Menu>> fetchbyid(int id) {
		ResponceStructure<Menu> responceStructure=new ResponceStructure<>();
		Menu menu=menudao.fetchbyid(id);
		if(menu!=null) {
		responceStructure.setStatus(HttpStatus.FOUND.value());
		responceStructure.setMessage("successfully fetched");
		responceStructure.setData(menudao.fetchbyid(id));
		return new ResponseEntity<ResponceStructure<Menu>>(responceStructure,HttpStatus.FOUND);
	
	}
		else {
			throw new MenuIdNotFound();
		}
	}
	public Menu updateBoth(int id,Menu menu) {
	 
		return menudao.updateBoth(id, menu);
	}
	public ResponceStructure<Menu> deleteMenu(int id)
{
		ResponceStructure<Menu> responceStructure=new ResponceStructure<>();
		responceStructure.setStatus(HttpStatus.OK.value());
		responceStructure.setMessage("successfully deleted");
		responceStructure.setData(menudao.deleteMenu(id));
		return responceStructure;
	
		
}
}
