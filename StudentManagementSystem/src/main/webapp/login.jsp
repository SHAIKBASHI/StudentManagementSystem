<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Admin Login</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<div class="container">

		<h1>Admin Login</h1>

		<%
		String status =
		(String)request.getAttribute("status");

		if(status != null){
		%>

		<h3><%=status %></h3>

		<%
		}
		%>

		<form action="login" method="post">

			<input type="email"
				name="email"
				placeholder="Enter Email"
				required>

			<input type="password"
				name="password"
				placeholder="Enter Password"
				required>

			<button>Login</button>

		</form>

	</div>

</body>

</html>