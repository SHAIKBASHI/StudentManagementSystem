package com.sms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

@WebServlet("/findAll")
public class GetAllStudents extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		StudentDAO dao = new StudentDAO();

		List<Student> studentList =
				dao.getAllStudents();

		RequestDispatcher rd =
				request.getRequestDispatcher("viewstudents.jsp");

		request.setAttribute("studentList",
				studentList);

		rd.forward(request, response);

	}
}