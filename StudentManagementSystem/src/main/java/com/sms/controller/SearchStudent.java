package com.sms.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

@WebServlet("/search")
public class SearchStudent extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String email =
				request.getParameter("email");

		StudentDAO dao = new StudentDAO();

		Student student =
				dao.searchStudent(email);

		if(student.getId()!=0) {

			RequestDispatcher rd =
					request.getRequestDispatcher("edit.jsp");

			request.setAttribute("student",
					student);

			rd.forward(request, response);

		} else {

			RequestDispatcher rd =
					request.getRequestDispatcher("search.jsp");

			request.setAttribute("status",
					"Student Not Found");

			rd.forward(request, response);
		}

	}
}