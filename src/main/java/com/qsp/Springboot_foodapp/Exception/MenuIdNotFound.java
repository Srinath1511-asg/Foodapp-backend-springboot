package com.qsp.Springboot_foodapp.Exception;

public class MenuIdNotFound extends RuntimeException{
	
	private String message="menu id is not found";

	public String getMessage() {
		return message;
	}
	
	

}
