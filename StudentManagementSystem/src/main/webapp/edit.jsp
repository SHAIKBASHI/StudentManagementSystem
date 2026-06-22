<%@page import="com.sms.model.Student"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%
String admin =
(String)session.getAttribute("admin");

if(admin == null){

	response.sendRedirect("login.jsp");
}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Edit Student</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<nav>

	<a href="dashboard.jsp">Dashboard</a>

	<a href="register.jsp">Add Student</a>

	<a href="findAll">View Students</a>

	<a href="search.jsp">Search Student</a>

	<a href="logout">Logout</a>

</nav>

	<div class="container">

		<h1>Edit Student</h1>

		<%
		Student student =
		(Student)request.getAttribute("student");
		%>

		<form action="edit">

			<input type="hidden"
				name="id"
				value="<%=student.getId()%>">

			<input type="text"
				name="name"
				value="<%=student.getName()%>"
				required>

			<input type="email"
				name="email"
				value="<%=student.getEmail()%>"
				required>

			<input type="text"
				name="course"
				value="<%=student.getCourse()%>"
				required>

			<input type="text"
				name="mobile"
				value="<%=student.getMobile()%>"
				required>

			<button>Update Student</button>

		</form>

	</div>

</body>

</html>