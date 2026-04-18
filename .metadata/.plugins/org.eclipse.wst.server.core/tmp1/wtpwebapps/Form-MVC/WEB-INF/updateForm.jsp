<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<center>
<h1>Form for Reservation</h1>
<form:form action="updateDetails" modelAttribute="update" >
<form:input  path="id" placeholder="Enter your ID"/>
<form:input path="firstName" placeholder="Enter your First Name"/>
<br><br>
<form:input path="LastName" placeholder="Enter your last Name"/>
<br><br>
<form:input path="Amount" placeholder="Enter the Amount" />
<br><br>
<input type=submit value="Submit">
</form:form>
</center>
</body>
</html>