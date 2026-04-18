<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>

<h1>Your Registration is successful</h1>

<h1>Your Details</h1>
<h4>Name: ${user.name}</h4>
<h4>User Name: ${user.userName}</h4>
<h4>Password: ${user.password}</h4>
<h4>City: ${user.city}</h4>
<h4>Hobbies: ${user.hobby}</h4>
<h4>Gender: ${user.gender}</h4>
<h4>Email: ${user.communicate.email}</h4>
<h4>Phone: ${user.communicate.phone}</h4>

</center>
</body>
</html>