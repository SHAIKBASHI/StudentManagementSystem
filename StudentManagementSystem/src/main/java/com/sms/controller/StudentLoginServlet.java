package com.sms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.sms.dao.StudentDAO;

@WebServlet("/studentlogin")
public class StudentLoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String email =
				request.getParameter("email");

		String mobile =
				request.getParameter("mobile");

		StudentDAO dao = new StudentDAO();

		boolean status =
				dao.userLogin(email, mobile);

		if(status) {

			HttpSession session =
					request.getSession();

			session.setAttribute("student", email);

			response.sendRedirect("studentdashboard.jsp");

		} else {

			request.setAttribute("status",
					"Invalid Credentials");

			request.getRequestDispatcher(
					"studentlogin.jsp")
			.forward(request, response);
		}
	}
}