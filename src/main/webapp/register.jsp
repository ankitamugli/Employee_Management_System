<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>Sign up form</h1>
<form action="register" method="post">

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
<td>Enter your name:</td>
<td><input type="text" name="name"></td>
</tr>

<tr>
<td>Enter your phone no:</td>
<td><input type="tel" name="phone"></td>
</tr>

<tr>
<td>Enter your mail:</td>
<td><input type="email" name="mail"></td>
</tr>

<tr>
<td>Enter your password:</td>
<td><input type="password" name="password"></td>
</tr>

<tr>
<td>Enter your conform password:</td>
<td><input type="password" name="confirm"></td>
</tr>

<tr>
<td></td>
<td><input type="submit" name="register"></td>

</tr>


</table>
</form>


</body>
</html>