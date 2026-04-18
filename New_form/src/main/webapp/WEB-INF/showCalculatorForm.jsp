<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
#error{
color:red;
position:fixed;
}
</style>
<body>
<a href="sign_in/Form">Sign in</a>
<center>
<h1>Calculator</h1>
<form:form action="processResult" method="get" modelAttribute="calculate">
<h3>UserName</h3>
<form:input path="userName"/>
<form:errors path="userName" id="error"/>
<br><br>
<h3>Second Name</h3>
<form:input path="secondName"/>
<form:errors path="secondName" id="error"/>
<br><br>
<form:checkbox path="termAndCondition" id="check"/>
<label>I am agree with this</label>
<form:errors path="termAndCondition" id="error"/>
<br><br>
<input type="submit" value="Calculate"/>
</form:form>
</center>
</body>
</html>