package com.mvc.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mvc.dao.StudentDao;
import com.mvc.model.Student;
@WebServlet("/EnrollServlet")
public class EnrollServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	Student student;
	StudentDao dao=new StudentDao();
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String student_name=request.getParameter("student_name");
		String student_email=request.getParameter("student_email");
		String phone_number=request.getParameter("phone_number");
		String course_name=request.getParameter("course_name");
		String course_duration=request.getParameter("course_duration");
		String mode=request.getParameter("mode");
		student=new Student(student_name,student_email,phone_number,course_name,course_duration,mode);
		try {
			dao.savestudent(student);
			request.setAttribute("student", student);
			request.getRequestDispatcher("success.jsp").forward(request, response);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
}
