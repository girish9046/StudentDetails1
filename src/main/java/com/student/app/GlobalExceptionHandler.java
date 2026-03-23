package com.student.app;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.student.app.error.ErrorResponse;
import com.student.app.error.ResourceNotFoundException;
import com.student.app.response.Response;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@Autowired
	public Response response;
	
	@Autowired
	public ErrorResponse errorResponse;


	@ExceptionHandler({ResourceNotFoundException.class})
	public ResponseEntity<Response> handleResourceNotFoundException(ResourceNotFoundException ex,
			WebRequest request) {
		System.out.println("..................handleResourceNotFoundExceptionhandleResourceNotFoundException.......");

		HttpStatus status = HttpStatus.NOT_FOUND; // 404
		 errorResponse = new ErrorResponse(status.value(), status.getReasonPhrase(), ex.getMessage(),
				((ServletWebRequest) request).getRequest().getRequestURI(),new Date());

		 response.getErrorResponseList().add(errorResponse); 
		return new ResponseEntity<>(response, status);
	}
	
	  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	  @ExceptionHandler(NoHandlerFoundException.class)
	  public ResponseEntity<Response>  notFoundHandler(Exception ex,
				WebRequest request) {
		System.out.println("..................handleExceptionhandleException.......");

		HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR; // 500
		 errorResponse = new ErrorResponse(status.value(), status.getReasonPhrase(), ex.getMessage(),
				((ServletWebRequest) request).getRequest().getRequestURI(),new Date());

		response.getErrorResponseList().add(errorResponse); 
		return new ResponseEntity<>(response, status);
	}

//	@ExceptionHandler(Error.class)
//	public ResponseEntity<Response> handleError(Error ex,
//			WebRequest request) {
//		System.out.println("..................handleErrorhandleError.......");
//
//		HttpStatus status = HttpStatus.NOT_FOUND; // 404
//		 errorResponse = new ErrorResponse(status.value(), status.getReasonPhrase(), ex.getMessage(),
//				((ServletWebRequest) request).getRequest().getRequestURI(),new Date());
//
//		response.setErrorResponse(errorResponse); 
//		return new ResponseEntity<>(response, status);
//	}
	// You can add more @ExceptionHandler methods for other custom or built-in
	// exceptions
}
