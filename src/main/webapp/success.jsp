<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Enroll success</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f4f8;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 400px;
        margin: 50px auto;
        background-color: white;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 0 10px lightgray;
    }

    h1 {
        text-align: center;
        color: green;
    }

    p {
        font-size: 16px;
        margin: 15px 0;
    }

    a {
        display: block;
        text-align: center;
        background-color: #007bff;
        color: white;
        padding: 12px;
        text-decoration: none;
        border-radius: 5px;
        margin-top: 20px;
    }

    a:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>
	<div class="container">
    <h1>Enrollment Successful!</h1>
    <p>Student Name:${student.student_name}</p>
    <p>Email:${student.student_email}</p>
    <p>Phone Number:${student.phone_number}</p>
    <p>Course Name:${student.course_name}</p>
    <p>Course Duration:${student.course_duration}</p>
    <p>Course Mode:${student.mode}</p>
    <a href="index.html">Enroll Another Student</a>
</div>
<a href="GetStudentsServlet">View Enrolled Students</a>
</body>
</html>