<%@ page language="java" contentType="text/html; charset=UTF-8"

    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>   

    

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>JSTL Demo</title>

</head>

<body>



<h2>welcome to jstl core tag</h2>

<c:set var="name" value="Anamika"/>



<h3>Hello,<c:out value="${name}"/></h3>



<c:if test="${not empty name}">

<p>Name is available</p>

</c:if>



</body>

</html>