package com.student.app.service.impl;

import com.student.app.error.ErrorResponse;
import com.student.app.error.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;

import com.student.app.dao.intf.StudentDaoIntf;
import com.student.app.model.Student;
import com.student.app.response.Response;
import com.student.app.service.intf.StudentServiceIntf;

@Service("studentServicemysql")
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class StudentServiceMysql implements StudentServiceIntf {

	// private final ErrorResponse errorResponse = new ErrorResponse();

	@Autowired
	@Qualifier("studentmysqldao") //  //studentmysqldao //studentdaomysqlprocedure
	StudentDaoIntf studentdao;

	@Autowired
	Response response;

	@Autowired
	Student student;


	public void UpdateStudent(Student student) throws Exception {
		studentdao.UpdateStudent(student);
	}
	public void addStudent(Student student) throws Exception {
		studentdao.addStudent(student);
	}

	public void deleteStudent(String id) throws Exception {
		studentdao.deleteStudent(id);

	}

	public ArrayList<Student> getAllStudents() throws Exception {
		System.err.println("getAllStudentsmysqlgetAllStudentsmysqlgetAllStudentsmysql-----222");
		ArrayList<Student> studentslist = (ArrayList<Student>) studentdao.getAllStudents();
		return studentslist;
	}

	public Response getStudent(String id) throws Exception {
		student = studentdao.getStudent(id);
		response.setStudent(student);
		System.out.println(".........getId......" + student.getId());
		if (student.getId() == 0) {
			throw new ResourceNotFoundException("Item ID " + id + " not found");
		}
		System.out.println(".........getId.22....." + student.getId());
		return response;
	}

	@Override
	public ArrayList<Student> findAllByOrderByIdAsc() {
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public ArrayList<Student> findAllByOrderByIdAsc() {
//		// TODO Auto-generated method stub
//		return null;
//	}

}
