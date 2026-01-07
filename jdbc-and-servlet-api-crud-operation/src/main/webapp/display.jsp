<%@page import="java.util.List"%>
<%@page import="com.jspider.jdbc_and_servlet_api_crud_operation_dao.UserDao"%>
<%@page import="com.jspider.jdbc_and_servlet_api_crud_operation_dto.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<User> users = new UserDao().getAllUserDao();
	%>

	<table border="2">
		<tr>
			<th>id</th>
			<th>name</th>
			<th>email</th>
			<th>phone</th>
			<th colspan="2">action</th>
		</tr>
		<%
		for (User user : users) {
		%>
		<tr>
			<td><%=user.getId()%></td>
			<td><%=user.getName()%></td>
			<td><%=user.getEmail()%></td>
			<td><%=user.getPhone()%></td>
			<td><a href="edit.jsp?id=<%=user.getId()%>">EDIT</a></td>
			<td><a href="delete?id=<%=user.getId()%>">DELETE</a></td>
		</tr>
		<%
		}
		%>
	</table>
</body>
</html>