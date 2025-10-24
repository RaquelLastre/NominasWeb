<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Salario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/salario.css">
</head>
<body>
<script src="https://kit.fontawesome.com/abdee2c0e3.js" crossorigin="anonymous"></script>
<a class="icono" href="${pageContext.request.contextPath}/index.jsp"><i class="fa-solid fa-3x fa-rotate-left fa-flip-vertical" style="color: #000000;"></i></a>
<fieldset>
    <legend>
<form action="empresa" method="post">
    <input type="hidden" name="pagina" value="salario">
    <input type="text" name="dni">
    <button type="submit" id="buscar" class="botonAgrandar">Buscar</button>
</form>
    </legend>

<c:if test="${sueldo > 0}">
    <h3>Este empleado cobra ${sueldo} euros</h3>
</c:if>
</fieldset>
</body>
</html>
