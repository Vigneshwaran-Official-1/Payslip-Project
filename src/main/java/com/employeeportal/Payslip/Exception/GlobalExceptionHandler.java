package com.employeeportal.Payslip.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //----->for json response
public class GlobalExceptionHandler {


	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResponseNotFound(ResourceNotFoundException ex)
	{
		ErrorResponse error=new ErrorResponse(LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(),"Resource Not Found", ex.getMessage());
			return new ResponseEntity(error,HttpStatus.NOT_FOUND);
		
	}
			@ExceptionHandler(Exception.class)
			public ResponseEntity<String> handleAllExceptions(Exception exc) 
			{	
				return new ResponseEntity("Something went wrong "+exc.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
				
			}
			
}
