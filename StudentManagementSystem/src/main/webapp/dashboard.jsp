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

<title>Dashboard</title>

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

		<h1>Admin Dashboard</h1>

		<h3>Welcome Admin</h3>

		<p>
			Student Management System using
			JSP, Servlet, JDBC and MySQL.
		</p>

	</div>

</body>

</html>