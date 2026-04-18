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
<h1>Please Register Here</h1>
<form:form action="register" method="get" modelAttribute="user">
<h3>Name</h3>
<form:input path="name"/>
<form:errors path="name"/>
<br><br>
<h3>User Name</h3>
<form:input path="userName" placeholder="Enter your User Name"/>
<form:errors path="userName"/>
<br><br>
<h3>password</h3>
<form:password path="password" placeholder="Enter the your password" />
<form:errors path="password"/>
<br><br>
<form:select path="city" placeholder="Enter the your password">
        <form:option value="Ghaziabad" label="Ghaziabad"/>  
        <form:option value="Modinagar" label="Modinagar"/>  
        <form:option value="Meerut" label="Meerut"/>  
        <form:option value="Amristar" label="Amristar"/>  
</form:select>
<form:errors path="city"/>
<br><br>
Hobbies:  
        Cricket<form:checkbox path="hobby" value="Cricket"/>  
        Dance<form:checkbox path="hobby" value="Dance"/>  
        Reading<form:checkbox path="hobby" value="Reading"/> 
        <form:errors path="hobby"/> 
        <br><br>
          Gender:   
        Male<form:radiobutton path="Gender" value="Male"/>  
        Female<form:radiobutton path="Gender" value="Female"/> 
             <form:errors path="Gender"/>  
        <br><br>
<input type=submit value="Register">
</form:form>
</center>

</body>
</html>