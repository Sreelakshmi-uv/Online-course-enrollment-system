<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.Student" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Total enrollment</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f4f8;
        padding: 20px;
    }

    h1 {
        text-align: center;
        color: #333;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background-color: white;
        margin-top: 20px;
    }

    th, td {
        border: 1px solid #ccc;
        padding: 12px;
        text-align: center;
    }

    th {
        background-color: #007bff;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    a {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 15px;
        background-color: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
</style>

</head>
<body>
	
		<%
			List<Student> students=(List<Student>) request.getAttribute("students");
			if(students!=null){
		%>
		 <h2>Total Enrolled Students: <%= students.size() %></h2>
		<table>
			<tr>
				<th>Student id</th>
				<th>Student name</th>
				<th>Student email</th>
				<th>Phone number</th>
				<th>Course name</th>
				<th>Course duration</th>
				<th>Mode</th>
			</tr>
			<%
			for(Student s:students){
			%>
				<tr>
					<td><%= s.getStudent_id() %></td>
					<td><%=s.getStudent_name() %></td>
					<td><%=s.getStudent_email() %></td>
					<td><%=s.getPhone_number() %></td>
					<td><%=s.getCourse_name() %></td>
					<td><%=s.getCourse_duration() %></td>
					<td><%=s.getMode() %></td>
				</tr>
		<%
				}
			}
		%>
	</table>
	<a href="index.html">Enroll Student</a>
</body>
</html>