<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<body>
<h1 style="color:blue">Welcome to my jsp project</h1>
<!-- storing some data at application level -->
<%
application.setAttribute("message", "this is java class");
%>
</body>
</html>