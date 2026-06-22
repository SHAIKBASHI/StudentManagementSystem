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

@WebServlet("/edit")
public class EditStudent extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		Student obj = new Student();

		obj.setId(Integer.parseInt(
				request.getParameter("id")));

		obj.setName(request.getParameter("name"));

		obj.setEmail(request.getParameter("email"));

		obj.setCourse(request.getParameter("course"));

		obj.setMobile(request.getParameter("mobile"));

		StudentDAO dao = new StudentDAO();

		boolean status = dao.editStudent(obj);

		RequestDispatcher rd =
				request.getRequestDispatcher("findAll");

		if(status) {

			request.setAttribute("status",
					"Student Updated Successfully");

			rd.forward(request, response);

		} else {

			request.setAttribute("status",
					"Error in Updating Student");

			rd.forward(request, response);
		}

	}
}