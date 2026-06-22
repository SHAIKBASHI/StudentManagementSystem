<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Student Login</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<div class="container">

		<h1>Student Login</h1>

		<%
		String status =
		(String)request.getAttribute("status");

		if(status != null){
		%>

		<h3><%=status %></h3>

		<%
		}
		%>

		<form action="studentlogin" method="post">

			<input type="email"
				name="email"
				placeholder="Enter Email"
				required>

			<input type="text"
				name="mobile"
				placeholder="Enter Mobile Number"
				required>

			<button>Student Login</button>

		</form>

		<br>

		<a href="login.jsp">
			Admin Login
		</a>

	</div>

</body>

</html>