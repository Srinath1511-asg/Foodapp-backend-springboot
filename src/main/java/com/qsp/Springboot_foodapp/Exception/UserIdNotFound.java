package com.qsp.Springboot_foodapp.Exception;

public class UserIdNotFound extends RuntimeException{
	
	private String message="id not found";
	public String getMessage() {
		return message;
	}




	public UserIdNotFound() {
		
	}

}
