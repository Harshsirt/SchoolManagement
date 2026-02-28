<%@ page import="Management.entity.*" %>
<%
Student s=(Student)request.getAttribute("student");
%><!DOCTYPE h2 PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<h2>EDIT STUDENT</h2>

<form action="update" method="post">
ID: <input type="text" name="id" value="<%=s.getId()%>" readonly><br>
Name: <input type="text" name="name" value="<%=s.getName()%>"><br>
Age: <input type="text" name="age" value="<%=s.getAge()%>"><br>
<input type="submit" value="UPDATE">
</form>