package com.deloitte.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deloitte.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex) {
		
		ErrorResponse errorResponse = new ErrorResponse();
		
		errorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException ex) {
		
		ErrorResponse errorResponse = new ErrorResponse();
		
		errorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}

	@ExceptionHandler(GlobalException.class)
	public ResponseEntity<ErrorResponse> handlerGlobalException(GlobalException ex) {
		
		ErrorResponse errorResponse = new ErrorResponse();
		
		errorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
	}

}
