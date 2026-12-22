<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resumen del pedido</title>
    <link rel="stylesheet" type="text/css" href="estilo.css">
</head>
<body>

    <h1>Resumen del pedido</h1>

    <!-- Se muestra la lista de productos en el carrito -->
    <table width="80%">
        <tr>
            <th>Título del CD</th>
            <th>Cantidad</th>
            <th>Importe</th>
        </tr>
        <!-- Recorrer la lista de CDs en el carrito -->
        <c:forEach var="cd" items="${carrito.listaCD}">
            <tr>
                <td>${cd.descripcion}</td>
                <td>${cd.cantidad}</td>
                <td>${cd.importe}</td>
            </tr>
        </c:forEach>
    </table>

    <br>

    <!-- Mostrar el precio final -->
    <table width="20%">
        <tr>
            <th>Precio final</th>
        </tr>
        <tr>
            <td>${carrito.importeTotal}</td>
        </tr>
    </table>

    <br>

    <!-- Contenedor de botones -->
    <div class="botones">

        <!-- Botón para volver al carrito -->
        <form action="tienda" method="get">
            <!-- Se manda el formulario con nombre volverCarrito -->
            <!-- el input oculto sirve para identificar la acción -->
            <input type="hidden" name="volverCarrito" value="volverCarrito">
            <input type="image" src="imagenes/carrito.avif" width="200" height="200" alt="Volver al carrito">
            <p>Volver al carrito</p>
        </form>

        <!-- Botón proceder al pago -->
        <form action="tienda" method="get">
            <!-- Se manda el formulario con nombre irSesion -->
            <!-- el input oculto sirve para identificar la acción -->
            <input type="hidden" name="irSesion" value="irSesion">
            <input type="image" src="imagenes/dinero.avif" width="200" height="200" alt="Proceder al pago">
            <p>Pagar</p>
        </form>
    </div>
</body>
</html>