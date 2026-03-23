package com.student.app.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Option 1: Use @ResponseStatus for simple cases

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Resource not found with the given ID")
public class ResourceNotFoundException extends RuntimeException  {
	
    public ResourceNotFoundException(String message) {
    	System.out.println("..................ResourceNotFoundExceptionResourceNotFoundException.......");
        super(message);
    }
}
