<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
  
    


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<div align="center">
<form action="getinfo" method="get" > 

<input type="text" name="id"/>

<input type=submit value="Search">
</form>


    <h2>List of Reservation </h2>
       <table border="1" cellpadding="5">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Last Name</th>
            <th>Amount</th>
        </tr>
        
        <c:forEach var="reservation" items="${listCustomer}">
        <tr>
            
             <td>${reservation.id}</td>
            <td>${reservation.firstName}</td>
            <td>${reservation.lastName}</td>
            <td>${reservation.amount}</td>
            
        </tr>
        </c:forEach>
    </table>
    </div>
</body>
</html>