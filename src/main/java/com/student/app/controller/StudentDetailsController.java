/**
 * 
 */
package com.student.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.app.error.ResourceNotFoundException;
import com.student.app.model.Student;
import com.student.app.response.Response;
import com.student.app.service.intf.StudentServiceIntf;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 
 */
@RestController
@RequestMapping("/api/student")
public class StudentDetailsController {
	
	@Autowired
	@Qualifier("studentServicemysql") //"studentServiceHiber" //"studentServicemysql" //"studentServicecb"
	StudentServiceIntf studentService; 
	

	// to load existing student form details
	@Operation(summary = "Retrieve a book by its ID", description = "Fetches details of a specific book using its unique identifier.")
    @ApiResponse(
        responseCode = "200",
        description = "Student found successfully",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = Student.class))
    )	
    @ApiResponse(
            responseCode = "404",
            description = "Student not found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
    @ApiResponse(
            responseCode = "400",
            description = "Wrong Input",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))
        )
	@GetMapping(value = "/loadStudent/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Response> loadStudentDetails(@PathVariable("id") @NotNull(message = "ID cannot be null") @Min(1) String id) throws Exception {
		String encString = null;
		Response response = null;
		try {
			response = studentService.getStudent(id);
		} 
		catch (ResourceNotFoundException e) {
			throw new ResourceNotFoundException("");
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new Exception();
		}
		return new ResponseEntity<Response>(response, HttpStatus.OK);
	}

}
