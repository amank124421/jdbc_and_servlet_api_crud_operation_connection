<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

  <form action="userRegister" method="get">
	
		<label>USERID:</label><br>
		<input type="text" placeholder="enter user id" name="id"><br>
		<label>USERNAME:</label><br>
		<input type="text" placeholder="enter user name" name="name"><br>
		
		<label>USEREMAIL:</label><br>
		<input type="text" placeholder="enter user email" name="email"><br>
		
		<label>USERPASSWORD:</label><br>
		<input type="text" placeholder="enter user password" name="password"><br>
		
		<label>USERPHONE:</label><br>
		<input type="tel" placeholder="enter user phone" name="phone"><br>
		
		<input type="submit" value="REGISTER">
	
	</form>
</body>
</html>