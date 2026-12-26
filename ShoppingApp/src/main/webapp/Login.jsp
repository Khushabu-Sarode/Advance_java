<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <p>  ${cookie.loginerror.value }  </p>

	<form action="logincheck" method="post">
		Username : <input type="text" name="uid" />
		<br/>
		Password : <input type="password" name="pwd" />
		<br/>
		<input type="submit" value="LOGIN" /> 
	</form>
</body>
</html>