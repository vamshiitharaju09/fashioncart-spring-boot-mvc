package com.products.fashioncart.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	 @ExceptionHandler(AdminNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleAdminNotFound(AdminNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 
	 @ExceptionHandler(AddressNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleAddressNotFound(AddressNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 
	 @ExceptionHandler(ProductNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleProductNotFound(ProductNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 
	 @ExceptionHandler(CustomerNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleCustomerNotFound(CustomerNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 @ExceptionHandler(OrderNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleOrderNotFound(OrderNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 
	 @ExceptionHandler(CarrierNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleCarrierNotFound(CarrierNotFoundException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }
	 
	 @ExceptionHandler(InvalidOtpException.class)
	    public ResponseEntity<Map<String, Object>> handleCarrierNotFound(InvalidOtpException ex) {

	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("status", HttpStatus.NOT_FOUND.value());
	        response.put("error", "Not Found");
	        response.put("message", ex.getMessage());

	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

}
