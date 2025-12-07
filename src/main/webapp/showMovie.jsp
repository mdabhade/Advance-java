<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="mov" class="example.bean.Movie" scope="session" />

<h1>Movie details</h1>
<h2>
 title: <jsp:getProperty 
  name="mov" property="title" /><br>
  length: <jsp:getProperty 
  name="mov" property="length"  /><br>
  rating: <jsp:getProperty 
  name="mov" property="rating" /><br>
</h2>
 

</body>
</html>