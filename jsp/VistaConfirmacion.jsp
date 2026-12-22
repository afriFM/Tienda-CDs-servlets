<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirmación de compra</title>
    <link rel="stylesheet" type="text/css" href="estilo.css">
</head>
<body>
    <h1>Se ha realizado la compra con éxito</h1>
    <p>Se ha realizado un pedido con el usuario ${usuario.email}</p>
    <br>

    <!-- tabla con la informacion del cliente -->
    <table width="40%">
        <tr>
            <th colspan="2">Información del cliente</th>
        </tr>
        <tr>
            <td>Nombre</td>
            <td>${usuario.nombre}</td>
        </tr>
        <tr>
            <td>Email</td>
            <td>${usuario.email}</td>
        </tr>
        <tr>
            <td>Tarjeta</td>
            <td>${usuario.tipoTarjeta} ****</td>
        </tr>
    </table>
    <br>

    <!-- tabla con la informacion del pedido -->
    <table width="20%">
        <tr>
            <th colspan="2" >Información del pedido</th>
        </tr>
        <tr>
            <td>Id de pedido</td>
            <td>#${pedido.id}</td>
        </tr>
        <tr>
            <td>Precio total</td>
            <td>${pedido.importeTotal}</td>
        </tr>
    </table>
    <br>

    <!-- tabla con la informacion de los cds comprados -->
    <table width="40%">
        <tr>
            <th>Título del CD</th>
            <th>Cantidad</th>
            <th>Importe</th>
        </tr>
        <c:forEach var="cd" items="${carrito.listaCD}">
            <tr>
                <td>${cd.titulo}</td>
                <td>${cd.cantidad}</td>
                <td>${cd.importe}</td>
            </tr>
        </c:forEach>
    </table>
    <br>

    <!-- boton para volver a la tienda -->
    <div class="botones">
        <form action="index.html" method="get">
            <!-- Se manda el formulario con nombre volver -->
            <!-- el input oculto sirve para identificar la acción -->
            <input type="hidden" name="volver" value="volver">
            <input type="image" src="imagenes/tienda.avif" width="200" height="200" alt="Volver a la tienda">
            <p>Volver a la tienda</p>
        </form>
    </div>

</body>
</html>