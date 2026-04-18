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

<form:form action="register" modelAttribute="Model">
<h3>Name</h3>
<form:input path="name" />
<form:errors path="name"/>
<input type=submit value="Register">
</form:form>

</body>
</html>