package com.qsp.Springboot_foodapp.Controller;

import java.security.Provider.Service;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.Springboot_foodapp.Service.UserService;
import com.qsp.Springboot_foodapp.dto.User;
import com.qsp.Springboot_foodapp.util.ResponceStructure;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	//@ApiOperation(value="api is used for saving")
	@PostMapping
	public ResponceStructure<User> saveUser(@Valid @RequestBody User user) {
		return userService.saveUser(user);
	}
	@GetMapping
	public ResponseEntity<ResponceStructure<User>> getUser(@Valid @RequestParam int id){
		return userService.fetchbyid(id);
	}
	@DeleteMapping
	public ResponseEntity<ResponceStructure<User>> deleteUser(int id){
		return userService.deleteUser(id);
	}
	@PutMapping
	public ResponseEntity<ResponceStructure<User>> updateUser(@RequestParam int id,@RequestBody User user){
		return userService.updateUser(id, user);
	}
}
