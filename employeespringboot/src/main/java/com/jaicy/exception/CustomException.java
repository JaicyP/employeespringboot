package com.jaicy.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ControllerAdvice
@RestControllerAdvice
public class CustomException {
	
	@ExceptionHandler(NullPointerException.class)
	@ResponseStatus(value = HttpStatus.BAD_GATEWAY , reason = "ID not Null")
	public void NullPointerException() {
		
	}
	
	@ExceptionHandler(ArithmeticException.class)
	@ResponseStatus(value = HttpStatus.BAD_GATEWAY , reason = "Invalid ID enter correct ID")
	public void ArithmeticException() {
		
	}

}
