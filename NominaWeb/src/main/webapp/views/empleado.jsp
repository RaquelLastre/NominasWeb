<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Empleado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/empleado.css">
</head>
<body>
<script src="https://kit.fontawesome.com/abdee2c0e3.js" crossorigin="anonymous"></script>
<a class="icono" href="${pageContext.request.contextPath}/index.jsp"><i class="fa-solid fa-3x fa-rotate-left fa-flip-vertical" style="color: #000000;"></i></a>
<fieldset><legend>
<form action="empresa" method="post">
    <input type="hidden" name="pagina" value="empleado">
    <input type="text" name="dni" id="introducirDni" placeholder="Introduzca un DNI">
    <button type="submit" id="buscar" class="botonAgrandar">Buscar</button>
</form>
</legend>

<c:if test="${empleado != null}">
    <form action="empresa" method="post">
    <input type="hidden" name="pagina" value="empleado_modificar">
    <input type="hidden" name="dni" value="${empleado.dni}">
    <table>
        <tr>
            <td class="th">Nombre</td>
            <td class="th">Sexo</td>
            <td class="th">Años</td>
            <td class="th">Categoria</td>
        </tr>
        <tr>
            <td><input name="nombre" value="${empleado.nombre}"></td>
            <td><input name="sexo" value="${empleado.sexo}"></td>
            <td> <input name="anyos" value="${empleado.anyos}"></td>
            <td><input name="categoria" value="${empleado.categoria}"></td>
        </tr>
    </table>
</c:if>
</fieldset>
<c:if test="${empleado != null}">
<button type="submit" id="modificar" class="botonAgrandar">Modificar</button>
</c:if>
</form>
</body>
</html>
