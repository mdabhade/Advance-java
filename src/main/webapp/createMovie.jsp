<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- instantiating a java bean : movie -->
<jsp:useBean 
  class="example.bean.Movie" id="mov" scope="session" />
<!-- assigning values to all the properties -->
 <jsp:setProperty 
  name="mov" property="*" />
  <h1>Movie created.</h1>
  <h1>To view details <a href="showMovie.jsp">click here</a></h1>
</body>
</html>