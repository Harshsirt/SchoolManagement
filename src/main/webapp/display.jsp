<%@ page import="java.util.*,Management.entity.*" %>


<h2>STUDENTS</h2>

<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Age</th><th>Edit</th><th>Delete</th>
</tr>

<%
List<Student> list=(List<Student>)request.getAttribute("list");
for(Student s:list){
%>
<tr>
<td><%=s.getId()%></td>
<td><%=s.getName()%></td>
<td><%=s.getAge()%></td>
<td><a href="edit?id=<%=s.getId()%>">Edit</a></td>
<td><a href="delete?id=<%=s.getId()%>">Delete</a></td>
</tr>
<% } %>
</table>