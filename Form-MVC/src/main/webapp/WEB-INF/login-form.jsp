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
<form:form action="login">
<form:input path="userName" placeholder="Enter your First Name"/>
<br><br>
<form:input path="password" placeholder="Enter your last Name"/>
<br><br>
<input type="submit" value="Login"> 
</form:form>
</body>
</html>