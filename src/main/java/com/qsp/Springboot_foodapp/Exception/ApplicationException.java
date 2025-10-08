package com.qsp.Springboot_foodapp.Exception;

import org.springframework.http.HttpHeaders;
import java.util.List;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.qsp.Springboot_foodapp.util.ResponceStructure;

@RestControllerAdvice
public class ApplicationException extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(UserIdNotFound.class)
	public ResponseEntity<ResponceStructure<String>> userIdnotfound(UserIdNotFound userIdNotFound) {
		ResponceStructure<String> responceStructure=new ResponceStructure<>();
		responceStructure.setStatus(HttpStatus.NOT_FOUND.value());
		responceStructure.setMessage("user id is not found in database");
		responceStructure.setData(userIdNotFound.getMessage());
		return new ResponseEntity<ResponceStructure<String>>(responceStructure,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(MenuIdNotFound.class)
	public ResponseEntity<ResponceStructure<String>> userIdnotfound(MenuIdNotFound menuIdNotFound) {
		ResponceStructure<String> responceStructure=new ResponceStructure<>();
		responceStructure.setStatus(HttpStatus.NOT_FOUND.value());
		responceStructure.setMessage("user id is not found in database");
		responceStructure.setData(menuIdNotFound.getMessage());
		return new ResponseEntity<ResponceStructure<String>>(responceStructure,HttpStatus.NOT_FOUND);
	}
	@Override
protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		List<ObjectError> errors = ex.getAllErrors();
		Map<String, String> map = new HashMap<>();
		for (ObjectError error : errors) {
			String message = error.getDefaultMessage();
			String fieldName = ((FieldError) error).getField();
			map.put(fieldName, message);
		}
		return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
	}

}
