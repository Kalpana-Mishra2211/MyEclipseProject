<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<body>

<h1>Form for Reservation</h1>
<form:form  action="submitForm" modelAttribute="reservation">
<form:input path="firstName" placeholder="enter your first name" />
<br>
<form:input path="lastName" placeholder="enter your last name"/>
<br>
<form:input path="amount" placeholder="enter your amount"/>
<input type=submit value="Submit">
</form:form>


</body>
</html>