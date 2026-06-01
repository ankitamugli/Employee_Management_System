<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



<h1>Login Page</h1>

<form action="login" method="post">
<%
String sucessMessage=(String) request.getAttribute("sucess");
if(sucessMessage !=null){
	%>
	<h3 style="color:green;"><%=sucessMessage %></h3>
	<%
	}
	%>
	
	<%
	String errorMessage=(String) request.getAttribute("error");
	if(errorMessage !=null){
		%>
		<h3 style="color:green;"><%=errorMessage %></h3>
		<%
		}
		%>
		

<table>

<tr>
<td>Enter mail:</td>
<td><input type="email" name="mail"></td>
</tr>

<tr>
<td>Enter your password:</td>
<td><input type="password" name="password"></td>
</tr>

<tr>
<td>
<button type="submit">Login</button>
</td>

<td>
<a href="forgotpassword.html">Forgot Password</a>
</td>
</tr>

</table>

</form>



</body>
</html>