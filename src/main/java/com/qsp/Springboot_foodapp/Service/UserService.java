package com.qsp.Springboot_foodapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.Springboot_foodapp.Exception.UserIdNotFound;
import com.qsp.Springboot_foodapp.dao.Userdao;
import com.qsp.Springboot_foodapp.dto.User;
import com.qsp.Springboot_foodapp.util.ResponceStructure;

import lombok.AllArgsConstructor;

@Service
public class UserService {

	@Autowired
	private Userdao userdao;
	
	public ResponceStructure<User> saveUser(User user) {
		ResponceStructure<User> responceStructure=new ResponceStructure<User>();
		responceStructure.setStatus(HttpStatus.CREATED.value());
		responceStructure.setMessage("successfully inserted");
		responceStructure.setData(userdao.saveUser(user));
		return responceStructure;
	}
	public ResponseEntity<ResponceStructure<User>> fetchbyid(int id) {
		ResponceStructure<User> responceStructure=new ResponceStructure<User>();
         User user=userdao.getUser(id);
         if(user!=null) {
		responceStructure.setStatus(HttpStatus.FOUND.value());
		responceStructure.setMessage("successfully inserted");
		responceStructure.setData(userdao.getUser(id));
		return new ResponseEntity<ResponceStructure<User>>(responceStructure, HttpStatus.FOUND);
	}
         else {
        	 throw new UserIdNotFound();
         }
	}
	public ResponseEntity<ResponceStructure<User>> deleteUser(int id){
	ResponceStructure<User> responceStructure=new ResponceStructure<User>();
	User user=userdao.deleteUser(id);
	if(user!=null) {
     responceStructure.setStatus(HttpStatus.OK.value());
     responceStructure.setMessage("successfully deleted");
     responceStructure.setData(userdao.deleteUser(id));
     return new ResponseEntity<ResponceStructure<User>>(responceStructure,HttpStatus.OK);
	
	
}
	else{
		throw new UserIdNotFound();
		}
	}
	
	public ResponseEntity<ResponceStructure<User>> updateUser(int id,User user){
		ResponceStructure<User> responceStructure=new ResponceStructure<User>();
	     responceStructure.setStatus(HttpStatus.OK.value());
	     responceStructure.setMessage("successfully updated");
	     responceStructure.setData(userdao.updateUser(id, user));
	     return new ResponseEntity<ResponceStructure<User>>(responceStructure,HttpStatus.OK);
		
	
}}
