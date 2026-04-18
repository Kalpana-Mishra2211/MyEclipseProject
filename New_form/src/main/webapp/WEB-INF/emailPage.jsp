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
<form:form action="emailDone" modelAttribute="email">
<h1>Hi ${calculate.userName}</h1>
<h1>Send this Result to Your Email</h1>
<label>Email</label>
<form:input path="email"/>
<input type="submit" value="send"/>
</form:form>
</center>
</body>
</html>