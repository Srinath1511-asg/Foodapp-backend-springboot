package com.qsp.Springboot_foodapp.dto;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.TableGenerators;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
 
@Entity
@Data//it will generate getters and setters and constructor implicitly
   @Table(name="userr")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	private int userId;
	@NotNull(message = "plz add all attributes")
	@NotBlank(message = "attribute cant be blank")
	private String userName;
	@NotNull(message = "plz add all attributes")
	@NotBlank(message = "attribute cant be blank")

	private String userEmail;
	private int userPassword;
	private String userAddress;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public int getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(int userPassword) {
		this.userPassword = userPassword;
	}
	public String getUserAddress() {
		return userAddress;
	}
	public void setUserAddress(String userAddress) {
		this.userAddress = userAddress;
	}
	
	

}
