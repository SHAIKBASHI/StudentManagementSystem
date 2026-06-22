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

<title>Register Student</title>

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

		<h1>Add Student</h1>

		<%
		String status = (String)request.getAttribute("status");

		if(status != null){
		%>

		<h3><%=status %></h3>

		<%
		}
		%>

		<form action="save">

			<input type="text"
				name="name"
				placeholder="Enter Student Name"
				required>

			<input type="email"
				name="email"
				placeholder="Enter Student Email"
				required>

			<input type="text"
				name="course"
				placeholder="Enter Course"
				required>

			<input type="text"
				name="mobile"
				placeholder="Enter Mobile Number"
				required>

			<button>Add Student</button>

		</form>

	</div>

</body>

</html>