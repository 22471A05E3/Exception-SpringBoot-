package com.nec.exception;

import java.time.LocalDateTime;
import com.nec.exception.ProductNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.nec.exception.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleProductNotFoundException(ProductNotFoundException pnfe){
		ErrorResponse error = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				pnfe.getMessage(),
				LocalDateTime.now()
				);
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND); 
				
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneralException(Exception e){
		ErrorResponse error=new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),e.getMessage(),LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
				
	}

}
