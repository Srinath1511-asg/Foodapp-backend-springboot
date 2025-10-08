package com.qsp.Springboot_foodapp.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.Springboot_foodapp.dto.User;
import com.qsp.Springboot_foodapp.repo.UserRepo;

@Repository
public class Userdao {
	
	@Autowired
	private UserRepo userrepo;
	
	public User saveUser(User user) {
		return userrepo.save(user);
	}
	public User getUser(int id){
		Optional<User> user=userrepo.findById(id);
		if(user.isPresent()) {
			return userrepo.findById(id).get();
		}
		else {
			return null;
		}
	}
	
	public User deleteUser(int id) {
		Optional<User> user1=userrepo.findById(id);
		if(user1.isPresent()) {
		User user=userrepo.findById(id).get();
		userrepo.delete(user);
		return user;
		
	}
		else {
		return null;
	}}
	public User updateUser(int id,User user) {
		user.setUserId(id);
		return userrepo.save(user);
	}

}
