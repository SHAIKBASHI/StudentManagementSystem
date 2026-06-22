package com.sms.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sms.dao.StudentDAO;

@WebServlet("/delete")
public class DeleteStudent extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int id =
				Integer.parseInt(request.getParameter("id"));

		StudentDAO dao = new StudentDAO();

		boolean status = dao.deleteStudent(id);

		RequestDispatcher rd =
				request.getRequestDispatcher("findAll");

		if(status) {

			request.setAttribute("status",
					"Student Deleted Successfully");

			rd.forward(request, response);

		} else {

			request.setAttribute("status",
					"Error in Deleting Student");

			rd.forward(request, response);
		}

	}
}