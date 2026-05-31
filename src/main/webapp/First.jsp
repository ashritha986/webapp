<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1> welcome to JSP</h1>
<h2> this is jsp page</h2>

<% 
int a =10, b=20;
int res = a+b;
out.println("sum: " +res);
%>
</body>
</html>