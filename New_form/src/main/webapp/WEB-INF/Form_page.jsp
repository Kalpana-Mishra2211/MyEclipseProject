<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
#error{
color:red;
position:fixed;
}
</style>
</head>
<body>

<center>
<h1>Please Register Here</h1>
<form:form action="register" method="get" modelAttribute="user">
<h3>Name</h3>
<form:input path="name"/>
<form:errors path="name" id="error"/>
<br><br>
<h3>User Name</h3>
<form:input path="userName" placeholder="Enter your User Name"/>
<form:errors path="userName" id="error"/>
<br><br>
<h3>password</h3>
<form:password path="password" placeholder="Enter the your password" />
<form:errors path="password" id="error"/>
<br><br>
<form:select path="city" placeholder="Enter the your password">
        <form:option value="Ghaziabad" label="Ghaziabad"/>  
        <form:option value="Modinagar" label="Modinagar"/>  
        <form:option value="Meerut" label="Meerut"/>  
        <form:option value="Amristar" label="Amristar"/>  
</form:select>
<form:errors path="city" id="error"/>
<br><br>
Hobbies:  
        Cricket<form:checkbox path="hobby" value="Cricket"/>  
        Dance<form:checkbox path="hobby" value="Dance"/>  
        Reading<form:checkbox path="hobby" value="Reading"/> 
        <form:errors path="hobby" id="error"/> 
        <br><br>
          Gender:   
        Male<form:radiobutton path="Gender" value="Male"/>  
        Female<form:radiobutton path="Gender" value="Female"/> 
             <form:errors path="Gender" id="error"/>  
        <br><br>
        <h1>Communicate</h1>
        <label>Email</label>
        <form:input path="communicate.email" placeholder="Enter your email"/>
        <br><br>
             <label>Phone</label>
        <form:input path="communicate.phone" placeholder="Enter Phone Number"/>
<input type=submit value="Register">
</form:form>
</center>

</body>
</html>