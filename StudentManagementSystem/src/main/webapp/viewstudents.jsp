<%@page import="java.util.List"%>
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

<title>View Students</title>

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

		<h1>All Students</h1>

		<%
		String status = (String)request.getAttribute("status");

		if(status != null){
		%>

		<h3><%=status %></h3>

		<%
		}
		%>

		<table>

			<tr>

				<th>ID</th>
				<th>Name</th>
				<th>Email</th>
				<th>Course</th>
				<th>Mobile</th>
				<th>Edit</th>
				<th>Delete</th>

			</tr>

			<%
			List<Student> studentList =
			(List<Student>)request.getAttribute("studentList");

			if(studentList != null){

				for(Student s : studentList){
			%>

			<tr>

				<td><%=s.getId()%></td>

				<td><%=s.getName()%></td>

				<td><%=s.getEmail()%></td>

				<td><%=s.getCourse()%></td>

				<td><%=s.getMobile()%></td>

				<td>

					<a href="search?email=<%=s.getEmail()%>">
						<button>Edit</button>
					</a>

				</td>

				<td>

					<a href="delete?id=<%=s.getId()%>">
						<button>Delete</button>
					</a>

				</td>

			</tr>

			<%
				}
			}
			%>

		</table>

	</div>

</body>

</html>