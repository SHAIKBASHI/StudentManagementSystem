<%@page import="com.sms.dao.StudentDAO"%>
<%@page import="com.sms.model.Student"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
String email =
(String)session.getAttribute("student");

if(email == null){

	response.sendRedirect("studentlogin.jsp");
}

StudentDAO dao = new StudentDAO();

Student student =
dao.getStudentByEmail(email);
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Student Dashboard</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<nav>

		<a href="studentdashboard.jsp">
			Dashboard
		</a>

		<a href="logout">
			Logout
		</a>

	</nav>

	<div class="container">

		<h1>Student Profile</h1>

		<table>

			<tr>
				<th>ID</th>
				<td><%=student.getId()%></td>
			</tr>

			<tr>
				<th>Name</th>
				<td><%=student.getName()%></td>
			</tr>

			<tr>
				<th>Email</th>
				<td><%=student.getEmail()%></td>
			</tr>

			<tr>
				<th>Course</th>
				<td><%=student.getCourse()%></td>
			</tr>

			<tr>
				<th>Mobile</th>
				<td><%=student.getMobile()%></td>
			</tr>

		</table>

	</div>

</body>

</html>