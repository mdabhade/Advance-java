<%@page import="java.awt.geom.Path2D"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.time.LocalDate,java.time.LocalTime"
    %>
<!DOCTYPE html>
<html>
<body>
<%-- Including the resource:demo.html --%>
<%@ include file="demo.html" %>
<%-- declaration some variable and defining some method --%>
<%!
int num=9;
public String saywelcome(String name){
	return "welcome"+name;
}
%>
<%-- accessing variable and method using an expression --%>
<h2>value of num=<%=num %></h2>
<h2>square of num=<%=num %>is<%=(num*num) %></h2>
<h2>reply from the method is=<%=saywelcome(" bleck") %></h2>
<%
for(int a=1;a<=5;a++){
%>
<h2>HELLO</h2>
<%}%>
<!-- system date and time -->
<%
LocalDate today=LocalDate.now();
LocalTime now=LocalTime.now();
%>
<h2>todays date is<%=today %></h2>
<h2>current time is<%=now %></h2>
<%
 String sessionId=session.getId();
%>
<h2>session id=<%=sessionId %></h2>
<%String servletName=
  config.getServletName();
  %>
  
  <h2>servlet name: <%=servletName %></h2>
  <!-- fetching apllication specific data -->
  <%
  Object appdata=application.getAttribute("message");
  %>
  <h2>app data=:<%=appdata %></h2>
  
</body>
</html>