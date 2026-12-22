<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Datos de pago</title>
    <link rel="stylesheet" type="text/css" href="estilo.css">
</head>
<body>

    <h1>Datos de pago</h1>

    <!-- Si hay mensaje de error -->
    <c:if test="${not empty errorLogin}">
        <p class="mensajeError">${errorLogin}</p>
    </c:if>

    <!-- Boton para cambiar a la vista de registro -->
    <form action="tienda" method="post">
        <!-- Se manda el formulario con nombre irRegistro -->
        <input type="submit" name="irRegistro" value="Registrate">
    </form>

    <br>

    <!-- Formulario para iniciar sesión -->
    <table width="40%">
        <tr>
            <th colspan="2" align="left">Usuario existente</th>
        </tr>
        <tr>
            <td colspan="2">
                <form action="tienda" method="post">

                    <div class="grupoForm">
                        <label>Email:</label>
                        <input type="email" name="email" required>
                    </div>

                    <div class="grupoForm">
                        <label>Contraseña:</label>
                        <input type="password" name="contrasenha" required>
                    </div>

                    <div class="grupoForm">
                        <!-- Se manda el formulario con nombre iniciarSesion -->
                        <input type="submit" name="iniciarSesion" value="Inicia sesion">
                    </div>
                </form>
            </td>
        </tr>
    </table>

    <br>

    <!-- Botón para volver al carrito -->
    <div class="botones">
        <form action="tienda" method="get">
            <!-- Se manda el formulario con nombre volverCarrito -->
            <!-- el input oculto sirve para identificar la acción -->
            <input type="hidden" name="volverCarrito" value="volverCarrito">
            <input type="image" src="imagenes/carrito.avif" width="200" height="200" alt="Volver al carrito">
            <p>Volver al carrito</p>
        </form>
    </div>

</body>
</html>