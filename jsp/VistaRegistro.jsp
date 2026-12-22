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

    <!-- Boton para cambiar a la vista de inicio de sesión -->
    <form action="tienda" method="post">
        <!-- Se manda el formulario con nombre irSesion -->
        <input type="submit" name="irSesion" value="Volver a iniciar sesión">
    </form>

    <br>

    <!-- Formulario para registrar un nuevo usuario -->
    <table width="40%">
        <tr>
            <th colspan="2" align="left">Crear cuenta</th>
        </tr>
        <tr>
            <td colspan="2">
                <form action="tienda" method="post">

                <div class="grupoForm">
                    <label>Nombre:</label>
                    <input type="text" name="nombre" required>
                </div>

                <div class="grupoForm">
                    <label>Email:</label>
                    <input type="email" name="email" required>
                </div>

                <div class="grupoForm">
                    <label>Contraseña:</label>
                    <input type="password" name="contrasenha" required>
                </div>

                <div class="grupoForm">
                    <!-- Desplegable para seleccionar el tipo de tarjeta -->
                    <label>Tipo de tarjeta:</label>
                    <select name="tipoTarjeta" required>
                        <option value=""> --Tipo de tarjeta-- </option>
                        <option value="Visa">Visa</option>
                        <option value="MasterCard">MasterCard</option>
                    </select>
                </div>

                <div class="grupoForm">
                    <label>Número de tarjeta:</label>
                    <input type="text" name="numTarjeta" placeholder="1234-5678-9012-3456" required>
                </div>
                <!-- Se manda el formulario con nombre registro -->
                <input class="grupoForm" type="submit" name="registro" value="Crear cuenta y pagar">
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