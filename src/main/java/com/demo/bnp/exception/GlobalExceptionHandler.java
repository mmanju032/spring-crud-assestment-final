package com.demo.bnp.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@ExceptionHandler(InternalServiceException.class)
	public ResponseEntity<ErrorResponse> handleInternalServiceException(InternalServiceException ex){
		
		LOGGER.debug("Inside handleInternalServiceException ::: {} " ,ex);
		
		ErrorResponse errorResponse = ErrorResponse.builder()
											.type(ex.getType())
											.location(ex.getLocation())
											.moreInfo(ex.getMoreInfo())
											.build();
		return new ResponseEntity<>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
	
	@ExceptionHandler(RecordNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleRecordNotFoundException(RecordNotFoundException ex){
		
		LOGGER.debug("Inside handleRecordNotFoundException ::: {} " ,ex);
		
		ErrorResponse errorResponse = ErrorResponse.builder()
											.type(ex.getType())
											.location(ex.getLocation())
											.moreInfo(ex.getMoreInfo())
											.build();
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		
	}

}
