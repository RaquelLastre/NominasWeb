<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Informacion</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/informacion.css">
</head>
<body>
<script src="https://kit.fontawesome.com/abdee2c0e3.js" crossorigin="anonymous"></script>
<a class="icono" href="${pageContext.request.contextPath}/index.jsp"><i class="fa-solid fa-3x fa-rotate-left fa-flip-vertical" style="color: #000000;"></i></a>
<table>
    <tr>
        <td class="h">DNI</td>
        <td class="h">Nombre</td>
        <td class="h">Sexo</td>
        <td class="h">Categoria</td>
        <td class="h">Años</td>
    </tr>
    <c:forEach var="emp" items="${empleados}">
        <tr>
            <td>${emp.dni}</td>
            <td>${emp.nombre}</td>
            <td>${emp.sexo}</td>
            <td>${emp.categoria}</td>
            <td>${emp.anyos}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
